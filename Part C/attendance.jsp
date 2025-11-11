<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Attendance</title>
</head>
<body>
    <h2>Attendance Form</h2>
    <form action="AttendanceServlet" method="POST">
        Student ID: <input type="text" name="studentid" required><br>
        Date: <input type="date" name="date" required><br>
        Status:
        <select name="status">
            <option value="Present">Present</option>
            <option value="Absent">Absent</option>
        </select><br>
        <input type="submit" value="Submit Attendance">
    </form>
</body>
</html>
