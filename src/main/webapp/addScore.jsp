<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add Score</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">
<h2>Add Score</h2>
<form action="addScore" method="post">
    <div class="mb-3">
        <label>Student ID</label>
        <input type="number" name="studentId" class="form-control" required>
    </div>
    <div class="mb-3">
        <label>Subject ID</label>
        <input type="number" name="subjectId" class="form-control" required>
    </div>
    <div class="mb-3">
        <label>Score 1</label>
        <input type="text" name="score1" class="form-control" required>
    </div>
    <div class="mb-3">
        <label>Score 2</label>
        <input type="text" name="score2" class="form-control" required>
    </div>
    <button type="submit" class="btn btn-primary">Save</button>
    <a href="index.jsp" class="btn btn-secondary">Back</a>
</form>
</body>
</html>
