DROP DATABASE IF EXISTS hrm_payroll;
CREATE DATABASE hrm_payroll
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE hrm_payroll;

-- Tài khoản
CREATE TABLE accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN','HR','PAYROLL','EMPLOYEE') NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Phòng ban
CREATE TABLE departments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Vị trí
CREATE TABLE positions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    base_salary DECIMAL(15,2) NOT NULL,
    allowance DECIMAL(15,2) DEFAULT 0, -- trợ cấp
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Nhân viên
CREATE TABLE employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_code VARCHAR(20) NOT NULL UNIQUE,
    full_name VARCHAR(100) NOT NULL,
    dob DATE,
    gender ENUM('MALE','FEMALE'),
    phone VARCHAR(20),
    email VARCHAR(100),
    department_id BIGINT,
    position_id BIGINT,
    account_id BIGINT,
    join_date DATE,
    status ENUM('WORKING','RESIGNED') DEFAULT 'WORKING',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (department_id) REFERENCES departments(id),
    FOREIGN KEY (position_id) REFERENCES positions(id),
    FOREIGN KEY (account_id) REFERENCES accounts(id)
);

-- Hợp đồng
CREATE TABLE contracts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT NOT NULL,
    contract_type ENUM('PROBATION','OFFICIAL','TEMPORARY') NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    base_salary DECIMAL(15,2) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(id)
);

-- Chấm công
CREATE TABLE attendance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT NOT NULL,
    work_date DATE NOT NULL,
    work_hours DECIMAL(5,2) DEFAULT 0,
    ot_hours DECIMAL(5,2) DEFAULT 0,
    type ENUM('WORK','LEAVE','HOLIDAY') NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(id),
    UNIQUE (employee_id, work_date)
);

-- Công thức tính lương
CREATE TABLE salary_config (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    formula TEXT NOT NULL,
    description VARCHAR(255),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Bảng lương
CREATE TABLE payroll (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id BIGINT NOT NULL,
    month INT NOT NULL,
    year INT NOT NULL,
    total_work_days INT,
    gross_salary DECIMAL(15,2),
    insurance_amount DECIMAL(15,2),
    tax_amount DECIMAL(15,2),
    net_salary DECIMAL(15,2),
    status ENUM('DRAFT','FINAL') DEFAULT 'DRAFT',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(id),
    UNIQUE (employee_id, month, year)
);

-- Phiếu lương
CREATE TABLE payslips (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    payroll_id BIGINT NOT NULL,
    file_path VARCHAR(255),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (payroll_id) REFERENCES payroll(id)
);

