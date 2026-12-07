create table pembayaran (
    
    id_pembayaran int auto_increment primary key,
    id_pemesanan int not null unique,
    jumlah_pembayaran int not null,
    status_pembayaran enum(
        'belum dibayar',
        'sudah dibayar'
    ) default 'belum dibayar',

    foreign key (id_pemesanan)
        references pemesanan(id_pemesanan),

    check (jumlah_pembayaran >= 0)
);