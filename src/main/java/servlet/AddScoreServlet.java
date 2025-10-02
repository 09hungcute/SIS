package servlet;

import dao.ScoreDAO;
import model.Score;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/addScore")
public class AddScoreServlet extends HttpServlet {
    private ScoreDAO dao = new ScoreDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        int studentId = Integer.parseInt(req.getParameter("studentId"));
        int subjectId = Integer.parseInt(req.getParameter("subjectId"));
        double score1 = Double.parseDouble(req.getParameter("score1"));
        double score2 = Double.parseDouble(req.getParameter("score2"));

        Score sc = new Score();
        sc.setStudentId(studentId);
        sc.setSubjectId(subjectId);
        sc.setScore1(score1);
        sc.setScore2(score2);

        dao.insert(sc);
        resp.sendRedirect("listStudents.jsp");
    }
}
