<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Directory</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9; }
        table { border-collapse: collapse; width: 100%; background-color: white; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #0056b3; color: white; }
        .btn { padding: 10px; background-color: #28a745; color: white; text-decoration: none; border-radius: 4px; display: inline-block; margin-bottom: 15px;}
        .btn-edit { background-color: #ffc107; color: black; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin-right:5px;}
        .btn-delete { background-color: #dc3545; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px;}
    </style>
</head>
<body>
<h2>University Student List</h2>
<a href="/students/new" class="btn">Enroll Student</a>
<a href="/courses" class="btn" style="background-color: #6f42c1; margin-left: 10px;">Course & Batch Dashboard</a>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Roll Number</th>
        <th>Course</th>
        <th>Batch</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="student" items="${students}">
        <tr>
            <td>${student.studentId}</td>
            <td>${student.fullName}</td>
            <td>${student.rollNumber}</td>
            <!-- See how we fetch data through the Batch entity now! -->
            <td>${student.batch.course.courseName}</td>
            <td>${student.batch.batchCode}</td>
            <td>
                <a href="/students/edit/${student.studentId}" class="btn-edit">Edit</a>
                <a href="/students/delete/${student.studentId}" class="btn-delete" onclick="return confirm('Are you sure?');">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>