package fr.rvander.swingy.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SwingyDatabaseAPI {

    private static SwingyDatabaseAPI instance = null;
    private Connection connection = null;
    private boolean connectionSuccess = true;
    private String connectionErrorMsg = "";
    private PreparedStatement insertHeroPs = null;
    private boolean insertionSuccess = true;
    private String insertionErrorMsg = "";
    private PreparedStatement updateHeroPs = null;
    private boolean updateSuccess = true;
    private String updateErrorMsg = "";

    private SwingyDatabaseAPI() {}

    public static SwingyDatabaseAPI getAPI() {
        if (instance == null) {
            return new SwingyDatabaseAPI();
        }
        return instance;
    }

    public void connect(String database) {
        this.connectionSuccess = true;
        this.connectionErrorMsg = "";
        if (this.connection == null) {
            if (database == "") {
                database = "~/.local/swingy/swingyDB";
            }
            String jdbcUrl = String.format(
                "jdbc:h2:%s;INIT=runscript from 'classpath:init.sql'",
                database
            );
            try {
                this.connection = DriverManager.getConnection(jdbcUrl);
            } catch (SQLException e) {
                this.connection = null;
                this.connectionSuccess = false;
                this.connectionErrorMsg = e.getMessage();
                return;
            }
        }
        else {
            this.connectionSuccess = false;
            this.connectionErrorMsg = "Already connected to a database.";
        }
    }

    public Connection getConnection() {
        return this.connection;
    }

    public boolean isConnected() {
        if (this.connection != null) {
            return true;
        }
        return false;
    }

    public boolean connectionSuccess() {
        return this.connectionSuccess;
    }

    public String connectionErrorMsg() {
        return this.connectionErrorMsg;
    }

    public void insertHero(Hero hero) {
        this.insertionSuccess = true;
        this.insertionErrorMsg = "";
        if (connection == null) {
            this.insertionSuccess = false;
            this.insertionErrorMsg = "No connection";
            return;
        }
        if (this.insertHeroPs == null) {
            try {
                this.insertHeroPs = connection.prepareStatement(
                    """
                    INSERT INTO heroes (
                        name,
                        heroClass,
                        experience,
                        attack,
                        defense,
                        maxHp,
                        currentHp,
                        helm,
                        weapon,
                        armor)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """
                );
            } catch (SQLException e) {
                this.insertionSuccess = false;
                this.insertionErrorMsg = e.getMessage();
                return;
            }
        }
        try {
            this.insertHeroPs.setString(1, hero.getName());
            this.insertHeroPs.setInt(2, hero.getHeroClass().getValue());
            this.insertHeroPs.setInt(3, hero.getExperience());
            this.insertHeroPs.setDouble(4, hero.getInternalAttack());
            this.insertHeroPs.setDouble(5, hero.getInternalDefense());
            this.insertHeroPs.setDouble(6, hero.getInternalMaxHp());
            this.insertHeroPs.setInt(7, hero.getCurrentHp());
            this.insertHeroPs.setBytes(
                8,
                ItemSerializer.toByteArray(hero.getHelm()));
            this.insertHeroPs.setBytes(
                9,
                ItemSerializer.toByteArray(hero.getWeapon()));
            this.insertHeroPs.setBytes(
                10,
                ItemSerializer.toByteArray(hero.getArmor()));
            this.insertHeroPs.execute();
        } catch (SQLException e) {
            this.insertionSuccess = false;
            this.insertionErrorMsg = e.getMessage();
            return;
        }
    }

    public boolean insertionSuccess() {
        return this.insertionSuccess;
    }

    public String insertionErrorMsg() {
        return this.insertionErrorMsg;
    }

    public void updateHero(Hero hero) {
        this.updateSuccess = true;
        this.updateErrorMsg = "";
        if (connection == null) {
            this.updateSuccess = false;
            this.updateErrorMsg = "No connection";
            return;
        }
        if (this.updateHeroPs == null) {
            try {
                this.updateHeroPs = connection.prepareStatement(
                    """
                    update HEROES
                    set heroClass = ?,
                        experience = ?,
                        attack = ?,
                        defense = ?,
                        maxHp = ?,
                        currentHp = ?
                    where name = ?
                    """
                );
            } catch (SQLException e) {
                this.updateSuccess = false;
                this.updateErrorMsg = e.getMessage();
                return;
            }
        }
        try {
            this.updateHeroPs.setInt(1, hero.getHeroClass().getValue());
            this.updateHeroPs.setInt(2, hero.getExperience());
            this.updateHeroPs.setDouble(3, hero.getInternalAttack());
            this.updateHeroPs.setDouble(4, hero.getInternalDefense());
            this.updateHeroPs.setDouble(5, hero.getInternalMaxHp());
            this.updateHeroPs.setInt(6, hero.getCurrentHp());
            this.updateHeroPs.setString(7, hero.getName());
            this.updateHeroPs.execute();
        } catch (SQLException e) {
            this.updateSuccess = false;
            this.updateErrorMsg = e.getMessage();
            return;
        }
    }

    public boolean updateSuccess() {
        return this.updateSuccess;
    }

    public String updateErrorMsg() {
        return this.updateErrorMsg;
    }

    public void disconnect() {
        if (connection == null) {
            return;
        }
        try {
            if (!connection.isClosed()) {
                insertHeroPs = null;
                connection.close();
            }
            connection = null;
        } catch (SQLException e) {
            connection = null;
        }
    }
}
