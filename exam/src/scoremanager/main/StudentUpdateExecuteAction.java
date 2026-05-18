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

public class StudentUpdateExecuteAction extends Action{
	public void execute(HttpServletRequest req, HttpServletResponse res)
		throws ServletException, IOException{

		try{
			// セッションデータからユーザーデータを取得
			HttpSession session = req.getSession();
			Teacher teacher = (Teacher)session.getAttribute("user");

			if (teacher==null){
				// セッションが切れている場合はログイン画面へリダイレクト
				res.sendRedirect("Login.action");
				return;
			}

			// リクエストパラメータから入力値を取得
			String studentNo = req.getParameter("studentNo");
			String name = req.getParameter("name");
			String entYearStr = req.getParameter("entYear");
			String classNum = req.getParameter("classNum");
			String isAttendStr = req.getParameter("isAttend");

			// チェックボックスの処理
			boolean isAttend = "true".equals(isAttendStr);

			// 入力値チェック
			Map<String, String> errors = new HashMap<>();

			if(studentNo==null || studentNo.trim().isEmpty()){
				errors.put("studentNo", "学生番号を入力してください。");
			}
			if(name==null || name.trim().isEmpty()){
				errors.put("name", "氏名を入力してください。");
			}
			if(entYearStr==null || entYearStr.trim().isEmpty()){
				errors.put("entYear", "入学年度を選択してください。");
			}
			if(classNum==null || classNum.trim().isEmpty()){
				errors.put("classNum", "クラスを選択してください。");
			}

			// エラーがある場合は入力画面に戻る
			if (!errors.isEmpty()){
				req.setAttribute("errors", errors);

				// 既存の学生データを取得して再表示
				StudentDao studentDAO = new StudentDao();
				Student student = studentDAO.get(studentNo);

				// 入力値を上書き(エラー箇所修正できるようにするため)
				if(student!=null){
					if(name!=null) student.setName(name);
					if(entYearStr!=null){
						try{
							student.setEntYear(Integer.parseInt(entYearStr));
						} catch(NumberFormatException e){
							// 入学年度が数値でない場合は無視
						}
					}
					if(classNum!=null) student.setClassNum(classNum);
					if(isAttendStr!=null) student.setAttend("true".equals(isAttendStr));

					req.setAttribute("student", student);
				}
				// 更新画面に戻る
				req.getRequestDispatcher("StudentUpdate.action?studentNo=" + studentNo).forward(req, res);
				return;
			}

			// 入力値をオブジェクトに変換
			int entYear = Integer.parseInt(entYearStr);
			// boolean isAttend = "true".equals(isAttendStr);

			// 学生データを取得
			StudentDao studentDAO = new StudentDao();
			Student student = studentDAO.get(studentNo);

			if(student==null){
				req.setAttribute("error", "更新対象の学生が見つかりません。");
				req.getRequestDispatcher("StudentList.action").forward(req,res);
				return;
			}

			// 学生オブジェクトを更新
			student.setName(name);
			student.setEntYear(entYear);
			student.setClassNum(classNum);
			student.setAttend(isAttend);

			// データベースを更新
			boolean result = studentDAO.save(student);

			if(result){
				// 更新成功
				req.getRequestDispatcher("student_update_done.jsp").forward(req, res);
			} else {
				// 更新失敗
				req.setAttribute("student", student);
				req.getRequestDispatcher("StudentUpdate.action").forward(req, res);
			}

		} catch(Exception e){
			req.getRequestDispatcher("error.jsp").forward(req, res);
		}
	}
}
