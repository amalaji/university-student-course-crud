<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Batches</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9; }
        /* Widened the table slightly to fit the new Actions column */
        table { border-collapse: collapse; width: 750px; background-color: white; margin-bottom: 20px;}
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #6f42c1; color: white; }
        .btn { padding: 10px 15px; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px; border:none; cursor:pointer;}
        .btn-on { background-color: #28a745; color:white; padding: 5px; text-decoration: none; border-radius: 3px;}
        .btn-off { background-color: #dc3545; color:white; padding: 5px; text-decoration: none; border-radius: 3px;}
    </style>
</head>
<body>
<h2>Batches for: ${course.courseName}</h2>
<a href="/courses" class="btn" style="background-color: #6c757d;">Back to Courses</a>
<br><br>

<table>
    <tr>
        <th>Batch Code</th>
        <th>Status</th>
        <th>Intake Control</th>
        <th>Actions</th> <!-- New Actions Header -->
    </tr>
    <c:forEach var="batch" items="${course.batches}">
        <tr>
            <td>${batch.batchCode}</td>
            <td><strong style="color: ${batch.intakeEnabled ? 'green' : 'red'};">${batch.intakeEnabled ? 'Open for Enrollment' : 'Intake Closed'}</strong></td>
            <td>
                <a href="/batches/toggle/${batch.batchId}" class="${batch.intakeEnabled ? 'btn-off' : 'btn-on'}">
                        ${batch.intakeEnabled ? 'Close Intake' : 'Re-open Intake'}
                </a>
            </td>
            <!-- New Edit and Delete Buttons (No onclick alert!) -->
            <td>
                <a href="/batches/edit/${batch.batchId}" class="btn" style="background-color: #ffc107; color: black; padding: 5px 10px;">Edit</a>
                <a href="/batches/delete/${batch.batchId}" class="btn" style="background-color: #dc3545; padding: 5px 10px;">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

<div style="background: white; padding: 15px; width: 720px; border: 1px solid #ddd;">
    <h3>Add New Batch</h3>
    <form:form action="/batches/save" modelAttribute="newBatch" method="post">
        <input type="hidden" name="courseId" value="${course.courseId}" />
        <label>Batch Code (e.g., Spring 2026):</label>
        <form:input path="batchCode" required="true" style="padding: 5px; margin: 0 10px;" />
        <button type="submit" class="btn" style="background-color: #28a745;">Save Batch</button>
    </form:form>
</div>
</body>
</html>