create table if not exists HEROES (
    id int primary key not null AUTO_INCREMENT,
    name varchar(15) unique not null,
    heroClass int not null,
    experience int not null,
    attack float not null,
    defense float not null,
    maxHp float not null,
    currentHp int not null
)