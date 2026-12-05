CREATE DATABASE IF NOT EXISTS college;
USE college;

DROP TABLE IF EXISTS student;

CREATE TABLE student(
    Student_id int primary key,
    Student_name Varchar(20) not null,
    Student_email Varchar(30) not null,
    Age int,
    Course Varchar(30) not null
);

insert into student (Student_id, Student_name, Student_email, Age, Course)
values
(1, "piyush", "piyush@gmail.com", 21, "java"),
(2, "Debss", "debss@gmail.com", 21, "javaScript"),
(3, "sassin", "sassin@gmail.com", 23, "python"),
(4, "Tanis", "tanis@gmail.com", 20, "Aiml"),
(5, "Gaurav", "gaurav@gmail.com", 21, "web"),
(6, "sahil", "sahil@gmail.com", 21, "Webcomputing"),
(7, "jafer", "jafer@gmail.com", 21, "Medical"),
(8, "Adi", "adi@gmail.com", 21, "AWS"),
(9, "tate", "tate@gmail.com", 21, "Mysql"),
(10, "unko", "unko@gmail.com", 21, "IT");

Select * from student;


SELECT * FROM student;

SELECT Student_id, Student_name FROM student
WHERE Age = 23;

SELECT * FROM student
WHERE Age = 21
ORDER BY Student_name ASC;

UPDATE student
SET Course = "Spring boot"
WHERE Age = 23;

SELECT Student_id, Student_name, Age, Course FROM student
WHERE Age = 23;

SELECT COUNT(*) AS student
FROM student;
