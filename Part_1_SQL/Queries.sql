SELECT * FROM Student
WHERE marks > 70;

SELECT AVG(marks) AS average_marks
FROM Student;

SELECT MAX(marks) AS max_marks
FROM Student;

SELECT * FROM Student
ORDER BY marks DESC;

SELECT s.name, s.email, c.course_name
FROM Student s
JOIN student_course sc ON s.id = sc.student_id
JOIN course c ON sc.course_id = c.course_id;