-- ============================================================
-- SCHEMA DATABASE SISTEM WORK ORDER PT ALEXANDER CIPTA KARYA
-- Modul 15: Tugas COTS ADPL (Backend Modular Monolith)
-- ============================================================

CREATE TABLE IF NOT EXISTS work_orders (
    id VARCHAR(20) PRIMARY KEY,
    pelanggan VARCHAR(100) NOT NULL,
    barang VARCHAR(100) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'Received',
    biaya DOUBLE NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Seed Data Awal Work Order (idempotent)
INSERT IGNORE INTO work_orders (id, pelanggan, barang, status, biaya) VALUES
('WO-001', 'Budi Santoso', 'Shaft Pompa', 'Process', 450000),
('WO-002', 'CV Logam Abadi', 'Flange Pipa', 'Received', 750000),
('WO-003', 'Ahmad Dani', 'Bushing Kuningan', 'Finish', 250000);

-- Seed Data Akun Pengguna (NFR-003 Role-Based Access)
INSERT IGNORE INTO users (username, password, full_name, role) VALUES
('admin', 'admin123', 'Administrator Bengkel', 'ADMIN'),
('operator', 'op123', 'Operator Bubut', 'OPERATOR');
