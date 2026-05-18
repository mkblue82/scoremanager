// 作成：上原

package scoremanager.main;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Teacher;
import tool.Action;

public class ClassNumCreateAction extends Action {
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
            request.setAttribute("class_num", "");

            request.getRequestDispatcher("/scoremanager/main/classNum_create.jsp").forward(request, response);

        } catch (Exception e) {
            request.getRequestDispatcher("ClassNumList.action").forward(request, response);
        }
    }
}
