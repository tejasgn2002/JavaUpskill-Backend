CREATE DATABASE school_db;
USE school_db;

CREATE TABLE  Student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(50) NOT NULL,
    dob DATE,
    marks INT
);

INSERT INTO Student (name, email, dob, marks) VALUES
('John Doe', 'johndoe@example.com', '2005-04-12', 85),
('Sarah Smith', 'sarah.smith@example.com', '2004-09-20', 72),
('Michael Lee', 'michael.lee@example.com', '2005-01-15', 68),
('Emily Brown', 'emily.brown@example.com', '2004-11-30', 90),
('David White', 'david.white@example.com', '2005-06-25', 75);



CREATE TABLE IF NOT EXISTS course (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    course_code VARCHAR(10) NOT NULL
);

INSERT INTO course (course_name, course_code) VALUES
('Java', 'JVA101'),
('CCP', 'CCP201'),
('Python', 'PYT301');


CREATE TABLE IF NOT EXISTS student_course (
    student_id INT,
    course_id INT,
    FOREIGN KEY (student_id) REFERENCES Student(id),
    FOREIGN KEY (course_id) REFERENCES course(course_id)
);

INSERT INTO student_course (student_id, course_id) VALUES
(1, 1),  
(1, 2),  
(2, 3), 
(3, 1),  
(4, 2);  



