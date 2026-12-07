create table ulasan (
    
    id_ulasan int auto_increment primary key,
    id_detail_pemesanan int not null unique,
    rating int not null,
    komentar text,

    foreign key (id_detail_pemesanan)
        references detail_pemesanan(id_detail_pemesanan),

    check (rating between 1 and 5)
);