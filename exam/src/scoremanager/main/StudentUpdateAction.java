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

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import tool.Action;

public class StudentUpdateAction extends Action{
	public void execute(HttpServletRequest req, HttpServletResponse res)
		throws ServletException, IOException{

		try{
			// セッションからユーザーデータを取得する
			HttpSession session = req.getSession();
			Teacher teacher = (Teacher)session.getAttribute("user");

			if (teacher==null){
				// セッションが切れている場合はログイン画面はリダイレクト
				res.sendRedirect("Login.action");
				return;
			}

			// 更新対象の学生IDを取得する
			String studentNo = req.getParameter("studentNo");
			if (studentNo==null || studentNo.isEmpty()){
				req.getRequestDispatcher("StudentList.action").forward(req, res);
				return;
			}

			// 学生の詳細データを取得する
			StudentDao studentDAO = new StudentDao();
			Student student = studentDAO.get(studentNo);

			if (student==null){
				req.getRequestDispatcher("StudentList.action").forward(req, res);
				return;
			}

			// クラスの一覧を取得
			ClassNumDao classNumDAO = new ClassNumDao();
			List<String> classNumList = classNumDAO.filter(teacher.getSchool());

			// 入学年度選択用リストの生成(現在年から5年前まで)
			List<Integer> yearList = new ArrayList<>();
			int currentYear = LocalDate.now().getYear();
			for (int i=0; i<5; i++){
				yearList.add(currentYear - i);
			}

			// 取得したデータをリクエスト属性に設定
			req.setAttribute("student", student);
			req.setAttribute("classNumList", classNumList);
			req.setAttribute("yearList", yearList);

			// 学生更新画面に遷移
			req.getRequestDispatcher("/scoremanager/main/student_update.jsp").forward(req,res);
		} catch(Exception e){
			e.printStackTrace(); // ログに出力
			req.getRequestDispatcher("error.jsp").forward(req, res);
		}
	}

}
