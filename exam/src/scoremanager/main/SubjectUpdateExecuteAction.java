// 作成：大島

package scoremanager.main;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectUpdateExecuteAction extends Action {

	@Override
	public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
		try {
			HttpSession session = req.getSession();
			Teacher teacher = (Teacher) session.getAttribute("user");

			if (teacher == null){
				res.sendRedirect("Login.action");
				return;
			}

			String cd = req.getParameter("cd");
			String name = req.getParameter("name");

			Subject subject  = new Subject();
			subject.setCd(cd);
			subject.setName(name);
			subject.setSchool(teacher.getSchool());

			SubjectDao dao = new SubjectDao();
			boolean success = dao.save(subject);

			if (success) {
				req.setAttribute("message", "科目情報を更新しました。");
				req.getRequestDispatcher("/scoremanager/main/subjectUpdateSuccess.jsp").forward(req, res);
			} else {
				req.setAttribute("message", "科目情報の更新に失敗しました。");
				req.getRequestDispatcher("/scoremanager/main/subjectUpdate.jsp").forward(req,  res);
			}
		} catch (Exception e) {
			e.printStackTrace();
			req.setAttribute("message", "エラーが発生しました。");
			req.getRequestDispatcher("error.jsp").forward(req, res);
		}
	}
}
