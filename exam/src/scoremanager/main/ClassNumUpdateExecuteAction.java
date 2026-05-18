// 作成：大島

package scoremanager.main;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.ClassNum;
import bean.Teacher;
import dao.ClassNumDao;
import tool.Action;

public class ClassNumUpdateExecuteAction extends Action {
	@Override
    public void execute(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            Teacher teacher = (Teacher) session.getAttribute("user");

            if (teacher == null) {
                res.sendRedirect("Login.action");
                return;
            }

            String oldClassNum = req.getParameter("old_class_num");
            String newClassNum = req.getParameter("new_class_num");

            List<String> errors = new ArrayList<>();

            if (newClassNum == null || newClassNum.trim().isEmpty()) {
                errors.add("新しいクラス番号を入力してください。");
            }

            if (!errors.isEmpty()) {
                req.setAttribute("errors", errors);

                ClassNum classNum = new ClassNum();
                classNum.setClass_num(oldClassNum);
                classNum.setSchool(teacher.getSchool());
                req.setAttribute("classNum", classNum);

                req.getRequestDispatcher("/scoremanager/main/classNumUpdate.jsp").forward(req, res);
                return;
            }

            ClassNumDao dao = new ClassNumDao();
            ClassNum currentClassNum = dao.get(oldClassNum, teacher.getSchool());

            boolean success = dao.save(currentClassNum, newClassNum);

            if (!success) {
                errors.add("更新に失敗しました。");
                req.setAttribute("errors", errors);
                req.setAttribute("classNum", currentClassNum);
                req.getRequestDispatcher("/scoremanager/main/classNumUpdate.jsp").forward(req, res);
                return;
            }

            res.sendRedirect("classNumUpdateSuccess.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("error.jsp").forward(req, res);
        }
    }
}
