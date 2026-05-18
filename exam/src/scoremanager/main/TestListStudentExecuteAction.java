// 作成：諸星

package scoremanager.main;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Teacher;
import bean.TestListStudent;
import dao.ClassNumDao;
import dao.StudentDao;
import dao.SubjectDao;
import dao.TestListStudentDao;
import tool.Action;


public class TestListStudentExecuteAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            // セッションからユーザーデータを取得
            HttpSession session = req.getSession();
            Teacher teacher = (Teacher)session.getAttribute("user");
            if (teacher == null) {
                // セッションが切れている場合はログイン画面へリダイレクト
                res.sendRedirect("Login.action");
                return;
            }

            // リクエストパラメータから入力値を取得
            String studentNo = req.getParameter("studentNo");

            // 学校情報を取得
            School school = teacher.getSchool();

            // ユーザーが所属している学校のクラスデータを取得
            ClassNumDao classNumDao = new ClassNumDao();
            List<String> classList = classNumDao.filter(school);

            // ユーザーが所属している学校の科目データを取得
            SubjectDao subjectDao = new SubjectDao();
            List<Subject> subjectList = subjectDao.filter(school);

            // 入学年度の選択肢を生成
            java.time.LocalDate now = java.time.LocalDate.now();
            int currentYear = now.getYear();
            int[] yearList = new int[5];
            for (int i = 0; i < 5; i++) {
                yearList[i] = currentYear - i;
            }

            // リクエスト属性に共通データを設定
            req.setAttribute("class_num_set", classList);
            req.setAttribute("subjectList", subjectList);
            req.setAttribute("ent_year_set", yearList);

            // 入力値チェック
            if (studentNo == null || studentNo.trim().isEmpty()) {
                // 学生番号が未入力の場合
                req.setAttribute("studentNo", "");
                req.getRequestDispatcher("/scoremanager/main/test_list_student.jsp").forward(req, res);
                return;
            }

            // 学生番号をリクエスト属性に設定
            req.setAttribute("studentNo", studentNo);

            // 学生情報を取得
            StudentDao studentDao = new StudentDao();
            Student student = studentDao.get(studentNo);

            if (student == null) {
                // 学生が見つからない場合
                req.setAttribute("studentNotFound", true);
                req.getRequestDispatcher("/scoremanager/main/test_list_student.jsp").forward(req, res);
                return;
            }

            // 学生の成績一覧を取得
            TestListStudentDao testListStudentDao = new TestListStudentDao();
            List<TestListStudent> scoreList = testListStudentDao.filter(student);

            // リクエスト属性に設定
            req.setAttribute("student", student);
            req.setAttribute("scoreList", scoreList);

            // 次の画面に遷移
            req.getRequestDispatcher("/scoremanager/main/test_list_student.jsp").forward(req, res);
        } catch (Exception e) {
            e.printStackTrace();
            req.getRequestDispatcher("error.jsp").forward(req, res);
        }
    }
}