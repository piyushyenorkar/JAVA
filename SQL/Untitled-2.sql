USE college;

CREATE TABLE departments(
    dept_id int PRIMARY KEY,
    dept_name VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE student_d(
    student_id INT PRIMARY KEY,
    full_name VARCHAR(30) NOT NULL,
    email VARCHAR(30) UNIQUE,
    age INT CHECK (age>=16),
    dept_id INT,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    CONSTRAINT fk_student_department
    FOREIGN KEY(dept_id) REFERENCES departments(dept_id)
);