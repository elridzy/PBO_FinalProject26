create table detail_jasa (
    
    id_detail_jasa int auto_increment primary key,
    id_kategori_jasa int not null,
    id_editor int not null,
    gambar_portofolio varchar(255) not null,
    nama_jasa varchar(100) not null,
    deskripsi_jasa text,
    harga_jasa int not null,
    tanggal_upload date default (current_date),

    foreign key (id_kategori_jasa)
        references kategori_jasa(id_kategori_jasa),

    foreign key (id_editor)
        references editor(id_editor)
);