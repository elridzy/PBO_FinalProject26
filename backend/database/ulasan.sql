create table ulasan (

    id_ulasan int auto_increment primary key,
    id_pemesanan int not null unique,
    rating int not null,
    komentar text,
    tanggal_ulasan datetime default current_timestamp,

    foreign key (id_pemesanan)
        references pemesanan(id_pemesanan)
);