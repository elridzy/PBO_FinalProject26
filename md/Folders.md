1. Model
Folder model berfungsi untuk menyimpan struktur data sesuai dengan tabel database.

2. CRUD
Folder crud berfungsi untuk menjalankan operasi database menggunakan query SQL, yaitu Create, Read, Update, dan Delete.

3. Service
Folder service berfungsi untuk mengatur logika bisnis aplikasi, seperti validasi data, perhitungan harga, dan pengolahan proses pemesanan.

4. Controller
Folder controller berfungsi sebagai penghubung antara tampilan (frame) dengan service. Controller menerima permintaan dari tampilan dan meneruskannya ke service.

5. Frame
Folder frame berfungsi untuk membuat tampilan antarmuka aplikasi menggunakan Java Swing.

Alur:
1. Main menjalankan aplikasi.
2. Frame menampilkan antarmuka dan menerima input pengguna.
3. Controller meneruskan permintaan ke Service.
4. Service mengolah data dan logika bisnis.
5. CRUD menjalankan perintah SQL.
6. Database Connection menghubungkan aplikasi ke MySQL.
7. Database menyimpan data.