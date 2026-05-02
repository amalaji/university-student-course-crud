<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Course Directory</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9; }
        h2 { color: #333; }
        table { border-collapse: collapse; width: 100%; background-color: white; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #17a2b8; color: white; }
        .btn { padding: 10px 15px; background-color: #17a2b8; color: white; text-decoration: none; border-radius: 4px; display: inline-block; margin-bottom: 15px;}
        .btn-batch { background-color: #6f42c1; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin-right: 5px;}
        .btn-edit { background-color: #ffc107; color: black; padding: 5px 10px; text-decoration: none; border-radius: 3px; margin-right: 5px;}
        .btn-delete { background-color: #dc3545; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px;}
        .nav-link { margin-left: 15px; text-decoration: none; color: #0056b3; font-weight: bold;}
    </style>
</head>
<body>
<h2>University Course Dashboard</h2>
<a href="/courses/new" class="btn">Add New Course</a>
<a href="/students" class="nav-link">Switch to Students</a>

<table>
    <tr>
        <th>Course ID</th>
        <th>Course Name</th>
        <th>Total Batches</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="course" items="${courses}">
        <tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>

            <!-- This dynamically counts how many batches belong to this course -->
            <td>${course.batches.size()}</td>

            <td>
                <a href="/courses/${course.courseId}/batches" class="btn-batch">Manage Batches</a>
                <a href="/courses/edit/${course.courseId}" class="btn-edit">Edit</a>
                <a href="/courses/delete/${course.courseId}" class="btn-delete">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>