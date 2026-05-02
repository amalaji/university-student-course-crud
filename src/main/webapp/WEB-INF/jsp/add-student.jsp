<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Student</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4f6f9; color: #333; margin: 40px; }
        .form-container { background: white; padding: 30px; max-width: 500px; border-radius: 8px; box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); border: 1px solid #e0e0e0; }
        .form-group { margin-bottom: 20px; }
        label { font-weight: bold; display: block; margin-bottom: 5px; }
        input[type="text"], select { width: 100%; padding: 10px; margin-top: 5px; display: block; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; font-size: 14px; }
        .btn { padding: 10px 20px; color: white; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; display: inline-block; font-size: 14px; font-weight: bold; transition: background-color 0.2s ease-in-out; }
        .btn-primary { background-color: #28a745; }
        .btn-primary:hover { background-color: #218838; }
        .btn-secondary { background-color: #6c757d; }
        .btn-secondary:hover { background-color: #5a6268; }
    </style>
</head>
<body>
<h2>${not empty student.studentId ? 'Edit Student Details' : 'Enroll New Student'}</h2>

<div class="form-container">
    <form:form action="/students/save" modelAttribute="student" method="post">
        <form:hidden path="studentId" />

        <div class="form-group">
            <label>Roll Number:</label>
            <form:input path="rollNumber" required="true" />
        </div>

        <div class="form-group">
            <label>Full Name:</label>
            <form:input path="fullName" required="true" />
        </div>

        <div class="form-group">
            <label>Select Course:</label>
            <select id="courseSelect" onchange="updateBatches()">
                <c:forEach var="course" items="${courses}">
                    <!-- Automatically selects the correct course when editing -->
                    <option value="${course.courseId}" ${student.batch != null && student.batch.course.courseId == course.courseId ? 'selected' : ''}>
                            ${course.courseName}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label>Select Batch (Only Open Intakes Shown):</label>
            <form:select path="batch.batchId" id="batchSelect">
                <!-- Javascript populates this -->
            </form:select>
        </div>

        <button type="submit" class="btn btn-primary">Save Student</button>
        <a href="/students" class="btn btn-secondary" style="margin-left: 10px;">Cancel</a>
    </form:form>
</div>

<script>
    var batches = [
        <c:forEach var="b" items="${activeBatches}">
        { id: ${b.batchId}, code: '${b.batchCode}', courseId: ${b.course.courseId} },
        </c:forEach>
    ];

    // We store the student's current batch ID in a variable so the dropdown remembers it when editing
    var currentBatchId = "${student.batch != null ? student.batch.batchId : ''}";

    function updateBatches() {
        var courseId = document.getElementById("courseSelect").value;
        var batchSelect = document.getElementById("batchSelect");

        batchSelect.innerHTML = "";

        batches.forEach(function(batch) {
            if (batch.courseId == courseId) {
                var option = document.createElement("option");
                option.value = batch.id;
                option.text = batch.code;

                // Auto-select the batch if we are on the Edit screen
                if (batch.id == currentBatchId) {
                    option.selected = true;
                }

                batchSelect.appendChild(option);
            }
        });

        // Clear the variable after the first load so it doesn't force the selection if the user changes courses manually
        currentBatchId = "";
    }

    window.onload = updateBatches;
</script>
</body>
</html>