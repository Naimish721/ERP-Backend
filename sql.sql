show databases;
create database university_erp;
use university_erp;
show tables;

select * from student;

-- department table
CREATE TABLE department (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    code VARCHAR(20) NOT NULL UNIQUE
);

-- user table
CREATE TABLE user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100) NOT NULL,
    role ENUM('STUDENT', 'FACULTY', 'ADMIN') NOT NULL
);

-- student table
CREATE TABLE student (
    id BIGINT PRIMARY KEY,
    roll_number VARCHAR(20) NOT NULL UNIQUE,
    department_id BIGINT,
    department VARCHAR(10) NOT NULL,
    section VARCHAR(10),
    FOREIGN KEY (id) REFERENCES user(id),
    FOREIGN KEY (department_id) REFERENCES department(id),
    FOREIGN KEY (alumni_id) REFERENCES alumni(id)
);

-- altering table
ALTER TABLE student
ADD COLUMN alumni_id BIGINT;

ALTER TABLE student
ADD CONSTRAINT fk_alumni
FOREIGN KEY (alumni_id) REFERENCES alumni(id);


-- alumni table
CREATE TABLE alumni (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    graduation_year VARCHAR(10),
    current_job VARCHAR(100),
    contact_info VARCHAR(100),
    FOREIGN KEY (student_id) REFERENCES student(id)
);

-- faculty table
CREATE TABLE faculty (
    id BIGINT PRIMARY KEY,
    department_id BIGINT,
    designation VARCHAR(50),
    FOREIGN KEY (id) REFERENCES user(id),
    FOREIGN KEY (department_id) REFERENCES department(id)
);

-- admin table
CREATE TABLE admin (
    id BIGINT PRIMARY KEY,
    position VARCHAR(50),
    FOREIGN KEY (id) REFERENCES user(id)
);

-- due table
CREATE TABLE due (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    type VARCHAR(50) NOT NULL,
    amount DOUBLE NOT NULL,
    status VARCHAR(20) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES student(id)
);

-- result table
CREATE TABLE result (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    course_code VARCHAR(20) NOT NULL,
    semester VARCHAR(20) NOT NULL,
    grade DOUBLE,
    FOREIGN KEY (student_id) REFERENCES student(id)
);

-- class schedule
CREATE TABLE class_schedule (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    faculty_id BIGINT,
    department_id BIGINT,
    batch VARCHAR(10) NOT NULL,
    section VARCHAR(10),
    course_code VARCHAR(20) NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    location VARCHAR(100),
    FOREIGN KEY (faculty_id) REFERENCES faculty(id),
    FOREIGN KEY (department_id) REFERENCES department(id)
);

-- attendance table
CREATE TABLE attendance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    class_schedule_id BIGINT,
    date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    FOREIGN KEY (student_id) REFERENCES student(id),
    FOREIGN KEY (class_schedule_id) REFERENCES class_schedule(id)
);

-- notice table
CREATE TABLE notice (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    posted_at DATETIME NOT NULL,
    posted_by_id BIGINT,
    FOREIGN KEY (posted_by_id) REFERENCES admin(id)
);

-- leave table
CREATE TABLE leave_ (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    reason TEXT,
    status VARCHAR(20) NOT NULL,
    FOREIGN KEY (user_id) REFERENCES user(id)
);

-- assignment table
CREATE TABLE assignment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    faculty_id BIGINT,
    class_schedule_id BIGINT,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    due_date DATE NOT NULL,
    FOREIGN KEY (faculty_id) REFERENCES faculty(id),
    FOREIGN KEY (class_schedule_id) REFERENCES class_schedule(id)
);