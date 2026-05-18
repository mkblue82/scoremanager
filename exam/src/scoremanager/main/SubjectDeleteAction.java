// 作成：大島

package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectDeleteAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		try {
			HttpSession session = req.getSession();
			Teacher teacher = (Teacher)session.getAttribute("user");

			if (teacher == null) {
				res.sendRedirect("Login.action");
				return;
			}

			String cd = req.getParameter("cd");

			if (cd == null || cd.isEmpty()) {
				res.sendRedirect("SubjectList.action");
				return;
			}

			SubjectDao Dao = new SubjectDao();
			Subject subject = Dao.get(cd, teacher.getSchool());

			if (subject == null) {
				res.sendRedirect("SubjectList.action");
				return;
			}

			req.setAttribute("subject", subject);
			req.getRequestDispatcher("/scoremanager/main/subjectDelete.jsp").forward(req,  res);

		} catch (Exception e) {
			e.printStackTrace();
			req.getRequestDispatcher("error.jsp").forward(req, res);
		}
	}
}
