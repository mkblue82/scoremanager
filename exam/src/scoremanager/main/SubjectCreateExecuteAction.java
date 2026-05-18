// 作成：田元

package scoremanager.main;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.School;
import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

public class SubjectCreateExecuteAction extends Action {

    public void execute(HttpServletRequest req, HttpServletResponse res)
            throws Exception, IOException {

        String cd = req.getParameter("cd");
        String name = req.getParameter("name");

        HttpSession session = req.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");
        School school = teacher.getSchool();

        boolean hasError = false;

        // 科目コードのバリデーション
        if (cd == null || cd.isEmpty()) {
            req.setAttribute("cdError", "科目コードを入力してください。");
            hasError = true;
        } else if (cd.length() != 3) {
            req.setAttribute("cdError", "科目コードは3文字で入力してください。");
            hasError = true;
        } else {
            SubjectDao sDao = new SubjectDao();
            Subject existing = sDao.get(cd, school);
            if (existing != null) {
                req.setAttribute("cdError", "科目コードが重複しています");
                hasError = true;
            }
        }

        // 科目名のバリデーション
        if (name == null || name.isEmpty()) {
            req.setAttribute("nameError", "科目名を入力してください。");
            hasError = true;
        }

        // 入力値を戻す
        req.setAttribute("cd", cd);
        req.setAttribute("name", name);

        // エラーがある場合は戻る
        if (hasError) {
            req.getRequestDispatcher("subject_create.jsp").forward(req, res);
            return;
        }

        // 登録処理
        Subject subject = new Subject();
        subject.setCd(cd);
        subject.setName(name);
        subject.setSchool(school);

        SubjectDao dao = new SubjectDao();
        dao.save(subject);

        req.getRequestDispatcher("/scoremanager/main/subject_create_done.jsp").forward(req, res);
    }
}
