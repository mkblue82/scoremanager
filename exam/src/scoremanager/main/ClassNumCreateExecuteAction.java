// 作成：上原

package scoremanager.main;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.ClassNum;
import bean.School;
import bean.Teacher;
import dao.ClassNumDao;
import tool.Action;

public class ClassNumCreateExecuteAction extends Action {
	public void execute(HttpServletRequest req, HttpServletResponse res)
            throws Exception, IOException {

        String classNumStr = req.getParameter("class_num");

        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        // セッション切れ対応
        if (teacher == null) {
            res.sendRedirect("Login.action");
            return;
        }

        School school = teacher.getSchool();

        boolean hasError = false;

        // クラス番号のバリデーション
        if (classNumStr == null || classNumStr.isEmpty()) {
            req.setAttribute("classNumError", "クラス番号を入力してください。");
            hasError = true;
        } else if (classNumStr.length() != 3) {
            req.setAttribute("classNumError", "クラス番号は3文字で入力してください。");
            hasError = true;
        } else {
            ClassNumDao dao = new ClassNumDao();
            ClassNum existing = dao.get(classNumStr, school);
            if (existing != null) {
                req.setAttribute("classNumError", "このクラス番号はすでに登録されています。");
                hasError = true;
            }
        }

        // 入力値の保持
        req.setAttribute("class_num", classNumStr);

        if (hasError) {
            req.getRequestDispatcher("/scoremanager/main/classNum_create.jsp").forward(req, res);
            return;
        }

        // クラスの登録処理
        ClassNum classNum = new ClassNum();
        classNum.setClass_num(classNumStr);
        classNum.setSchool(school);

        ClassNumDao dao = new ClassNumDao();
        dao.save(classNum);

        // 完了ページへ遷移
        req.getRequestDispatcher("/scoremanager/main/classNum_create_done.jsp").forward(req, res);
    }
}
