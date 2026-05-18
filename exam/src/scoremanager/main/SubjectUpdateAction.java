// 作成：大島

package scoremanager.main;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectUpdateAction extends Action {

	@Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
        	HttpSession session = req.getSession();
        	Teacher teacher = (Teacher) session.getAttribute("user");

        	if (teacher == null) {
        		res.sendRedirect("Login.action");
        		return;
        	}

        	String subjectCd = req.getParameter("cd");
        	if (subjectCd == null || subjectCd.isEmpty()) {
        		req.getRequestDispatcher("/scoremanager/main/subjectUpdate.jsp").forward(req, res);
        		return;
        	}

        	SubjectDao Dao = new SubjectDao();
        	Subject subject = Dao.get(subjectCd, teacher.getSchool());

        	if (subject == null) {
        		req.getRequestDispatcher("/scoremanager/main/subjectUpdate.jsp").forward(req, res);
        		return;
        	}

        	req.setAttribute("subject", subject);
        	req.getRequestDispatcher("/scoremanager/main/subjectUpdate.jsp").forward(req, res);
        } catch (Exception e) {
        	e.printStackTrace();
        	req.getRequestDispatcher("error.jsp").forward(req, res);
        }
    }
}
