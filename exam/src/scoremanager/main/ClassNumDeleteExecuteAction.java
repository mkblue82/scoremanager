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

public class ClassNumDeleteExecuteAction extends Action {
	@Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            Teacher teacher = (Teacher) session.getAttribute("user");

            if (teacher == null) {
                res.sendRedirect("Login.action");
                return;
            }

            String classnum = req.getParameter("class_num");

            if (classnum != null && !classnum.isEmpty()) {
            	// ClassNum オブジェクトを作って削除
                ClassNum classNum = new ClassNum();
                classNum.setClass_num(classnum);
                classNum.setSchool(teacher.getSchool());

                ClassNumDao dao = new ClassNumDao();
                dao.delete(classNum);
            }

            res.sendRedirect("classNumDeleteSuccess.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("error.jsp").forward(req, res);
        }
    }
}
