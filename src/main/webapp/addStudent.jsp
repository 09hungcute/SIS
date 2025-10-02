<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Thêm Sinh viên</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">

<h2>Thêm sinh viên</h2>

<form action="${pageContext.request.contextPath}/addStudent" method="post">
    <div class="mb-3">
        <label class="form-label">Mã sinh viên</label>
        <input type="text" name="studentCode" class="form-control" required>
    </div>

    <div class="mb-3">
        <label class="form-label">Họ tên</label>
        <input type="text" name="fullName" class="form-control" required>
    </div>

    <div class="mb-3">
        <label class="form-label">Địa chỉ</label>
        <input type="text" name="address" class="form-control" required>
    </div>

    <button type="submit" class="btn btn-primary">Save</button>
    <a href="${pageContext.request.contextPath}/listStudents.jsp" class="btn btn-secondary">Cancel</a>
</form>

</body>
</html>
