create table pemesanan (
    
    id_pemesanan int auto_increment primary key,
    id_customer int not null,
    tanggal_pemesanan datetime default current_timestamp,
    total_harga int not null,
    status_pemesanan varchar(20) default 'menunggu',

    foreign key (id_customer)
        references customer(id_customer)
);