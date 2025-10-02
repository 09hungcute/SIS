package servlet;

import dao.StudentDAO;
import model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        req.setCharacterEncoding("UTF-8"); // đảm bảo nhận dữ liệu tiếng Việt

        String code = req.getParameter("studentCode");
        String name = req.getParameter("fullName");
        String address = req.getParameter("address");

        Student s = new Student();
        s.setStudentCode(code);
        s.setFullName(name);
        s.setAddress(address);

        dao.insert(s);

        // Redirect tuyệt đối với context path
        resp.sendRedirect(req.getContextPath() + "/listStudents.jsp");
    }
}
