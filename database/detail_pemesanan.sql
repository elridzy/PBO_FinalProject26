create table detail_pemesanan (
    
    id_detail_pemesanan int auto_increment primary key,
    id_pemesanan int not null,
    id_detail_jasa int not null,
    jumlah_jasa int not null,
    harga_jasa int not null,
    subtotal int not null,

    foreign key (id_pemesanan)
        references pemesanan(id_pemesanan)
        on delete cascade,

    foreign key (id_detail_jasa)
        references detail_jasa(id_detail_jasa),

    check (jumlah_jasa >= 1),
    check (harga_jasa >= 0),
    check (subtotal >= 0)
);