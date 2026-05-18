// 作成：諸星

package scoremanager.main;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Student;
import bean.Teacher;
import dao.StudentDao;
import tool.Action;

public class StudentCreateExecuteAction extends Action {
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

            // リクエストパラメータから入力値を取得
            String studentNo = request.getParameter("studentNo");
            String name = request.getParameter("name");
            String entYearStr = request.getParameter("entYear");
            String classNum = request.getParameter("classNum");
            String isAttendStr = request.getParameter("isAttend");

            // 入力値チェック
            Map<String, String> errors = new HashMap<>();

            if (studentNo == null || studentNo.trim().isEmpty()) {
                errors.put("studentNo", "学生番号を入力してください。");
            }

            if (name == null || name.trim().isEmpty()) {
                errors.put("name", "氏名を入力してください。");
            }

            if (entYearStr == null || entYearStr.trim().isEmpty()) {
                errors.put("entYear", "入学年度を選択してください。");
            }

            if (classNum == null || classNum.trim().isEmpty()) {
                errors.put("classNum", "クラスを選択してください。");
            }

            // エラーがある場合は入力画面に戻る
            if (!errors.isEmpty()) {
                request.setAttribute("errors", errors);
                // 入力値を保持して画面に戻る
                request.setAttribute("studentNo", studentNo);
                request.setAttribute("name", name);
                request.setAttribute("entYear", entYearStr);
                request.setAttribute("classNum", classNum);
                request.setAttribute("isAttend", isAttendStr);

                // 学生登録画面にフォワード
                request.getRequestDispatcher("StudentCreate.action").forward(request, response);
                return;
            }

            // 入力値をオブジェクトに変換
            int entYear = Integer.parseInt(entYearStr);
            boolean isAttend = "true".equals(isAttendStr);

            // 学生オブジェクトの作成
            Student student = new Student();
            student.setNo(studentNo);
            student.setName(name);
            student.setEntYear(entYear);
            student.setClassNum(classNum);
            student.setAttend(isAttend);
            student.setSchool(teacher.getSchool());

            // 学生情報の重複チェック
            StudentDao studentDAO = new StudentDao();
            Student existingStudent = studentDAO.get(studentNo);

            if (existingStudent != null) {
                // 既に学生番号が登録されている場合
                request.setAttribute("isDuplicate", true); // 重複フラグをセット
                request.setAttribute("error", "学生番号が既に登録されています。");

                // 入力値を保持して画面に戻る
                request.setAttribute("studentNo", studentNo);
                request.setAttribute("name", name);
                request.setAttribute("entYear", entYearStr);
                request.setAttribute("classNum", classNum);
                request.setAttribute("isAttend", isAttendStr);

                request.setAttribute("student", student); // 学生オブジェクトをセット

                request.setAttribute("class_num_set", request.getAttribute("class_num_set"));
                request.setAttribute("ent_year_set", request.getAttribute("ent_year_set"));

                request.getRequestDispatcher("StudentCreate.action").forward(request, response);
                return;
            }

            // データベースに登録
            boolean result = studentDAO.save(student);

            if (result) {
                // 登録成功
                request.setAttribute("message", "学生情報を登録しました。");
                request.getRequestDispatcher("/scoremanager/main/student_create_done.jsp").forward(request, response);
            } else {
                // 登録失敗
                request.setAttribute("error", "学生情報の登録に失敗しました。");
                // 入力値を保持して画面に戻る
                request.setAttribute("studentNo", studentNo);
                request.setAttribute("name", name);
                request.setAttribute("entYear", entYearStr);
                request.setAttribute("classNum", classNum);
                request.setAttribute("isAttend", isAttendStr);

                request.getRequestDispatcher("StudentCreate.action").forward(request, response);
            }

        } catch (Exception e) {
            request.getRequestDispatcher("StudentCreate.action").forward(request, response);
        }
    }
}