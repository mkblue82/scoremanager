// 作成：大島

package scoremanager.main;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Teacher;
import dao.ClassNumDao;
import tool.Action;

public class ClassNumListAction extends Action {
	public void execute(
            HttpServletRequest request, HttpServletResponse response
    ) throws Exception {

        // セッションから教師情報を取得
        HttpSession session = request.getSession();
        Teacher teacher = (Teacher) session.getAttribute("user");

        // 学校コードを使ってクラス一覧を取得
        ClassNumDao dao = new ClassNumDao();
        List<String> classList = dao.filter(teacher.getSchool());

        // リクエストにセット
        request.setAttribute("classList", classList);

        // JSPにフォワード
        request.getRequestDispatcher("classNumList.jsp").forward(request, response);
    }
}
