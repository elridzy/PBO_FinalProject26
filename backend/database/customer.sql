create table customer (
    
    id_customer int auto_increment primary key,
    nama_customer varchar(100) not null,
    email varchar(100) not null unique,
    no_wa varchar(20) not null,
    password varchar(255) not null,
    tanggal_daftar datetime default current_timestamp
);