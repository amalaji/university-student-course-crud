<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Batch</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f6f9; color: #333; margin: 40px; }
        .form-container { background: white; padding: 30px; max-width: 500px; border-radius: 8px; box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); border: 1px solid #e0e0e0; }
        input[type="text"] { width: 100%; padding: 10px; margin-top: 5px; margin-bottom: 20px; display: block; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; font-size: 14px; }
        .btn { padding: 10px 20px; color: white; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; display: inline-block; font-size: 14px; font-weight: bold; transition: background-color 0.2s ease-in-out; }
        .btn-primary { background-color: #007bff; }
        .btn-primary:hover { background-color: #0056b3; }
        .btn-secondary { background-color: #6c757d; }
        .btn-secondary:hover { background-color: #5a6268; }
    </style>
</head>
<body>
<h2>Edit Batch Details</h2>

<div class="form-container">
    <form:form action="/batches/update" modelAttribute="batch" method="post">
        <form:hidden path="batchId" />

        <!-- Prevents the batch from being disconnected from its parent course -->
        <form:hidden path="course.courseId" />

        <label style="font-weight: bold;">Batch Code (Name):</label>
        <form:input path="batchCode" required="true" />

        <!-- Allows you to open/close student enrollments for this batch -->
        <div style="margin-bottom: 20px;">
            <label style="font-weight: bold; display: inline-block; margin-right: 10px;">Intake Enabled:</label>
            <form:checkbox path="intakeEnabled" style="width: auto; display: inline-block;" />
        </div>

        <button type="submit" class="btn btn-primary">Update Batch</button>
        <a href="/courses/${batch.course.courseId}/batches" class="btn btn-secondary" style="margin-left: 10px;">Cancel</a>
    </form:form>
</div>
</body>
</html>