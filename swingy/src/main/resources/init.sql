CREATE TABLE IF NOT EXISTS heroes (
    id INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    name VARCHAR(15) UNIQUE NOT NULL,
    heroClass INT NOT NULL,
    experience INT NOT NULL,
    attack FLOAT NOT NULL,
    defense FLOAT NOT NULL,
    maxHp FLOAT NOT NULL,
    currentHp INT NOT NULL,
    helm VARBINARY(511),
    weapon VARBINARY(511),
    armor VARBINARY(511))