create table pembayaran (
    
    id_pembayaran int auto_increment primary key,
    id_pemesanan int not null unique,
    tanggal_pembayaran datetime,
    jumlah_pembayaran int not null,
    bukti_pembayaran varchar(255),
    status_pembayaran varchar(20) default 'menunggu',

    foreign key (id_pemesanan)
        references pemesanan(id_pemesanan)
);