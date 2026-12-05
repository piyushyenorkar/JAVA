USE college;

DROP TABLE IF EXISTS Courses;

CREATE TABLE Courses(
    course_id int primary key,
    course_name VARCHAR(20) not null,
    fee int not null
);

INSERT INTO Courses (course_id, course_name, fee)
VALUES
(101, "java", 2000),
(102, "Spring Boot", 10400),
(103, "Javascript", 4000),
(104, "Python", 14000),
(105, "Full stack", 15000);

SELECT * FROM Courses
WHERE fee > 10000
ORDER BY fee DESC;

UPDATE Courses
SET fee = 13000
WHERE course_id = 101;

SELECT * FROM Courses;

DELETE FROM Courses
WHERE course_id = 103;

SELECT * FROM Courses;

SELECT COUNT(course_name) FROM Courses;
SELECT AVG(fee) FROM Courses;
SELECT MIN(fee) FROM Courses;
SELECT MAX(fee) FROM Courses;

SELECT Course, COUNT(*) FROM student
GROUP BY Course;



