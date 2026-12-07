create table pemesanan (
    
    id_pemesanan int auto_increment primary key,
    id_customer int not null,
    total_harga int not null,
    status_pemesanan enum(
        'menunggu balasan',
        'ditolak',
        'sedang dikerjakan',
        'selesai'
    ) default 'menunggu balasan',

    foreign key (id_customer)
        references customer(id_customer)
);