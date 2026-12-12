package fr.rvander.swingy.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SwingyDatabaseAPI {

    private static String jdbcUrl = "jdbc:h2:~/.local/swingy/swingyDB;" +
                                    "INIT=runscript from 'classpath:init.sql'";
    private static PreparedStatement insertHeroPs = null;
    private static Connection connection = null;

    public static Connection getConnection() {
        return connection;
    }

    public static void connect() throws SQLException {
        if (connection == null) {
            connection = DriverManager.getConnection(jdbcUrl);
        }
    }

    public static void insertHero(Hero hero) throws SQLException {
        if (insertHeroPs == null) {
            insertHeroPs = connection.prepareStatement(
                """
                insert into HEROES (
                name, heroClass, experience, attack, defense, maxHp, currentHp
                ) values (?, ?, ?, ?, ?, ?, ?)
                """
            );
        }
        insertHeroPs.setString(1, hero.getName());
        insertHeroPs.setInt(2, hero.getHeroClass().getValue());
        insertHeroPs.setInt(3, hero.getExperience());
        insertHeroPs.setDouble(4, hero.getInternalAttack());
        insertHeroPs.setDouble(5, hero.getInternalDefense());
        insertHeroPs.setDouble(6, hero.getInternalMaxHp());
        insertHeroPs.setInt(7, hero.getCurrentHp());
        insertHeroPs.execute();
    }

    public static void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
        connection = null;
    }
}
