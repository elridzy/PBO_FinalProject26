create table editor (

    id_editor int auto_increment primary key,
    username varchar(30) not null unique,
    no_wa varchar(20) not null,
    username_ig varchar(30)
);