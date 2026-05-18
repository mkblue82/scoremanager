// 作成：大島

package scoremanager.main;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.ClassNum;
import bean.Teacher;
import dao.ClassNumDao;
import tool.Action;

public class ClassNumUpdateAction extends Action {
	@Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            Teacher teacher = (Teacher) session.getAttribute("user");

            if (teacher == null) {
                res.sendRedirect("Login.action");
                return;
            }

            String classNumParam = req.getParameter("class_num");
            if (classNumParam == null || classNumParam.isEmpty()) {
                req.getRequestDispatcher("/scoremanager/main/classNumUpdate.jsp").forward(req, res);
                return;
            }

            ClassNumDao dao = new ClassNumDao();
            ClassNum classNum = dao.get(classNumParam, teacher.getSchool());

            if (classNum == null) {
                req.getRequestDispatcher("/scoremanager/main/classNumUpdate.jsp").forward(req, res);
                return;
            }

            req.setAttribute("classNum", classNum);
            req.getRequestDispatcher("/scoremanager/main/classNumUpdate.jsp").forward(req, res);
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("error.jsp").forward(req, res);
        }
    }
}
