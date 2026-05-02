<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Delete Course Warning</title>
</head>
<body style="font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9;">

<div style="background: white; padding: 30px; max-width: 500px; margin: 0 auto; border-top: 5px solid #dc3545; box-shadow: 0 4px 8px rgba(0,0,0,0.1); border-radius: 5px;">
    <h2 style="color: #dc3545; margin-top: 0;">Confirm Deletion</h2>

    <p>You are attempting to delete the course: <strong>${course.courseName}</strong></p>

    <div style="background: #fff3f3; padding: 15px; border-left: 4px solid #dc3545; margin-bottom: 20px;">
        <strong>Warning: Linked Data Detected</strong><br>
        Deleting this course will permanently destroy:
        <ul>
            <li><strong>${totalBatches}</strong> associated batches</li>
            <li><strong>${totalStudents}</strong> enrolled students</li>
        </ul>
    </div>

    <div style="display: flex; gap: 10px; margin-top: 20px;">
        <form action="/courses/delete/confirm" method="post" style="margin: 0;">
            <input type="hidden" name="courseId" value="${course.courseId}" />
            <button type="submit" style="padding: 10px 15px; background: #dc3545; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: bold;">Yes, Force Delete All</button>
        </form>

        <a href="/students" style="padding: 10px 15px; background: #ffc107; color: black; text-decoration: none; border-radius: 4px; font-weight: bold;">Go Reassign Students</a>
        <a href="/courses" style="padding: 10px 15px; background: #6c757d; color: white; text-decoration: none; border-radius: 4px; font-weight: bold;">Cancel</a>
    </div>
</div>

</body>
</html>