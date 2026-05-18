// 作成：諸星

package scoremanager.main;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.School;
import bean.Teacher;
import dao.ClassNumDao;
import tool.Action;

public class StudentCreateAction extends Action {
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

            // ユーザーが所属している学校のデータを取得
            School school = teacher.getSchool();

            // セレクトボックス用のクラスデータを取得
            ClassNumDao classNumDAO = new ClassNumDao();
            List<String> classNumList = classNumDAO.filter(school);
            request.setAttribute("class_num_set", classNumList);

            // 入学年度選択用リストの生成（現在年から5年前まで）
            List<Integer> entYearList = new ArrayList<>();
            int currentYear = LocalDate.now().getYear();
            for (int i = -10; i < 11; i++) {
                entYearList.add(currentYear + i);
            }
            request.setAttribute("ent_year_set", entYearList);

            // 学生登録画面にフォワード
            request.getRequestDispatcher("/scoremanager/main/student_create.jsp").forward(request, response);

        } catch (Exception e) {
            request.getRequestDispatcher("/student_list.jsp").forward(request, response);
        }
    }
}