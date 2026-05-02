<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Course Management</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f6f9; color: #333; margin: 40px; }
        .form-container { background: white; padding: 30px; max-width: 500px; border-radius: 8px; box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); border: 1px solid #e0e0e0; }
        input[type="text"] { width: 100%; padding: 10px; margin-top: 5px; margin-bottom: 20px; display: block; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; font-size: 14px; }
        .btn { padding: 10px 20px; color: white; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; display: inline-block; font-size: 14px; font-weight: bold; transition: background-color 0.2s ease-in-out; }
        .btn-primary { background-color: #28a745; }
        .btn-primary:hover { background-color: #218838; }
        .btn-secondary { background-color: #6c757d; }
        .btn-secondary:hover { background-color: #5a6268; }
    </style>
</head>
<body>
<h2>${not empty course.courseId ? 'Edit Course Details' : 'Add New Course'}</h2>

<div class="form-container">
    <form:form action="/courses/save" modelAttribute="course" method="post">
        <form:hidden path="courseId" />

        <label style="font-weight: bold;">Course Name:</label>
        <form:input path="courseName" required="true" />

        <button type="submit" class="btn btn-primary">Save Course</button>
        <a href="/courses" class="btn btn-secondary" style="margin-left: 10px;">Cancel</a>
    </form:form>
</div>
</body>
</html>