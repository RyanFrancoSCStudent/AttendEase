CREATE TABLE StudentAttendance (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  studentName VARCHAR(255),
  studentId VARCHAR(100),
  date DATE,
  status VARCHAR(50),
  remarks VARCHAR(255)
);
