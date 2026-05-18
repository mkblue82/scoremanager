// 作成：田元

package scoremanager.main;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Teacher;
import tool.Action;

public class SubjectCreateAction extends Action {
    public void execute(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        try {
            // セッションからユーザーデータを取得
            HttpSession session = request.getSession();
            Teacher teacher = (Teacher)session.getAttribute("user");

            if (teacher == null) {
                // セッションが切れている場合はログイン画面へリダイレクト
                response.sendRedirect("Login.action");
                return;
            }


            // 初期値（空）をセットしてリクエストに保持
            request.setAttribute("cd", "");
            request.setAttribute("name", "");

            // 科目登録画面にフォワード
            request.getRequestDispatcher("/scoremanager/main/subject_create.jsp").forward(request, response);

        } catch (Exception e) {
            request.getRequestDispatcher("SubjectList.action").forward(request, response);
        }
    }
}
