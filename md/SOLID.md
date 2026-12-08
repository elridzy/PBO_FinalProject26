1. Single Responsibility Principle (SRP)
Diterapkan pada folder model, crud, service, controller, dan frame. Setiap bagian memiliki tanggung jawab masing-masing.

2. Open/Closed Principle (OCP)
Diterapkan pada frame/CrudPanel.java melalui penggunaan FieldConfig agar konfigurasi CRUD dapat dikembangkan tanpa membuat ulang seluruh tampilan.

3. Liskov Substitution Principle (LSP)
Belum diterapkan secara jelas karena program belum menggunakan pewarisan class yang menunjukkan prinsip ini.

4. Interface Segregation Principle (ISP)
Belum diterapkan karena program belum menggunakan pemisahan interface berdasarkan kebutuhan class.

5. Dependency Inversion Principle (DIP)
Belum diterapkan sepenuhnya karena controller dan service masih bergantung langsung pada class konkret.