# WorkOrder Backend — Modular Monolith (Spring Boot)

Backend REST API untuk Sistem Pengelolaan Work Order **PT Alexander Cipta Karya** (Tugas COTS Modul 15 — Analisis dan Desain Perangkat Lunak).

## Arsitektur: Modular Monolith
Seluruh logika bisnis dan akses basis data dipisahkan dari aplikasi Frontend Desktop ke dalam backend Spring Boot dengan struktur modul domain vertikal:
- `module/workorder/` — Entitas `WorkOrder`, JPA Repository, `@Transactional` Service, dan REST Controller (`/api/work-orders`).
- `module/auth/` — Autentikasi berbasis role (`ADMIN` & `OPERATOR`) untuk memenuhi `FR-002` & `NFR-003` (`/api/auth/login`).
- `common/` — Penanganan error terpusat (`GlobalExceptionHandler` & `ApiError`).
- `src/main/resources/schema.sql` — Skema MySQL `db_work_order` (tabel `work_orders` & `users` beserta data awal).

## Daftar Endpoint REST API
| Method | Endpoint | Deskripsi |
| :--- | :--- | :--- |
| `POST` | `/api/auth/login` | Login pengguna (`admin/admin123` atau `operator/op123`) |
| `GET` | `/api/work-orders` | Mengambil seluruh daftar Work Order |
| `GET` | `/api/work-orders/{id}` | Mengambil detail Work Order berdasarkan ID |
| `GET` | `/api/work-orders/search?keyword=...` | Mencari Work Order berdasarkan ID, pelanggan, atau barang |
| `GET` | `/api/work-orders/next-id` | Menghasilkan ID otomatis berikutnya (`WO-xxx`) |
| `POST` | `/api/work-orders` | Menambahkan Work Order baru |
| `PUT` | `/api/work-orders/{id}` | Memperbarui data Work Order |
| `DELETE` | `/api/work-orders/{id}` | Menghapus Work Order (header `X-User-Role: ADMIN`) |
| `GET` | `/actuator/health` | Status kesehatan layanan (`NFR-005`) |

## Cara Menjalankan
1. Pastikan MySQL Server aktif (`localhost:3306`, user/pass sesuai `src/main/resources/application.properties`).
2. Jalankan perintah berikut:
   ```bash
   mvn spring-boot:run
   ```
3. Server berjalan pada `http://localhost:8080`.
