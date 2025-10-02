<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Student" %>
<%@ page import="dao.StudentDAO" %>
<%@ page import="model.Score" %>
<%@ page import="dao.ScoreDAO" %>

<html>
<head>
    <title>Student List</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="container mt-5">
<h2>Danh sách sinh viên</h2>

<a href="index.jsp" class="btn btn-secondary mb-3">⬅ Quay lại menu</a>

<table class="table table-bordered table-striped">
    <thead>
    <tr>
        <th>ID</th>
        <th>Code</th>
        <th>Full Name</th>
        <th>Address</th>
        <th>Subject</th>
        <th>Score1</th>
        <th>Score2</th>
        <th>Average</th>
        <th>Grade</th>
    </tr>
    </thead>
    <tbody>
    <%
        StudentDAO studentDAO = new StudentDAO();
        ScoreDAO scoreDAO = new ScoreDAO();

        List<Student> students = studentDAO.getAll(); // đúng với DAO
        for (Student s : students) {
            List<Score> scores = scoreDAO.findByStudentId(s.getStudentId()); // đúng với model
            if (scores.isEmpty()) {
    %>
    <tr>
        <td><%= s.getStudentId() %></td>
        <td><%= s.getStudentCode() %></td>
        <td><%= s.getFullName() %></td>
        <td><%= s.getAddress() %></td>
        <td colspan="5" class="text-center">Chưa có điểm</td>
    </tr>
    <%
    } else {
        for (Score sc : scores) {
            double avg = sc.getFinalScore(); // dùng hàm trong model
            String grade = sc.getGrade();    // dùng hàm trong model
    %>
    <tr>
        <td><%= s.getStudentId() %></td>
        <td><%= s.getStudentCode() %></td>
        <td><%= s.getFullName() %></td>
        <td><%= s.getAddress() %></td>
        <td><%= sc.getSubjectId() %></td>
        <td><%= sc.getScore1() %></td>
        <td><%= sc.getScore2() %></td>
        <td><%= avg %></td>
        <td><%= grade %></td>
    </tr>
    <%
                }
            }
        }
    %>
    </tbody>
</table>
</body>
</html>
