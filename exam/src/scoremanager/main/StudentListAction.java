// 作成：諸星

package scoremanager.main;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDao;
import dao.StudentDao;
import tool.Action;
// 学生リストを表示するためのアクションクラス
public class StudentListAction extends Action{
	public void execute(
			HttpServletRequest request, HttpServletResponse response
	) throws Exception{
		// セッションからユーザー情報(教師)を取得
		HttpSession session=request.getSession();
		Teacher teacher=(Teacher)session.getAttribute("user");
		String entYearStr = ""; //入力された入学年度
		String classNum = ""; //入力されたクラス番号
		String isAttendStr = ""; //入力された在学フラグ
		int entYear = 0; //入学年度
		boolean isAttend = false; //在学フラグ
		List<Student> students = null; //
		LocalDate todaysDate = LocalDate.now(); //LocalDateインスタンスを取得
		int year = todaysDate.getYear(); //現在の年を取得
		StudentDao sDao = new StudentDao(); //学生DAO
		ClassNumDao cNumDao = new ClassNumDao(); //クラス番号DAOを初期化
		// リクエストパラメータの取得
		entYearStr = request.getParameter("f1");
		classNum = request.getParameter("f2");
		isAttendStr = request.getParameter("f3");

		// 在学フラグが送信されていた場合
		if (isAttendStr != null) {
			// 在学フラグを立てる
			isAttend = true;
			// リクエストに在学フラグをセット
			request.setAttribute("f3", isAttendStr);
		}

		// ビジネスロジック
		if (entYearStr != null){
			// 数値に変換する
			entYear = Integer.parseInt(entYearStr);
		}
		// リストを初期化
		List<Integer> entYearSet = new ArrayList<>();
		// 10年前から1年後まで年をリストに追加
		for (int i = year - 10; i<year+1; i++){
			entYearSet.add(i);
		}
		// DBからデータを取得する
		// ログイン中ユーザーの学校コードをもとにクラス番号の一覧を取得
		List<String> list = cNumDao.filter(teacher.getSchool());

		// 検索条件に基づいてデータを取得
		if (entYear != 0 && classNum != null && !classNum.equals("0")) {
			// 入学年度とクラス番号を指定
			students = sDao.filter(teacher.getSchool(), entYear, classNum, isAttend);
		} else if (entYear != 0) {
			// 入学年度のみ指定
			students = sDao.filter(teacher.getSchool(), entYear, isAttend);
		} else {
			// 指定なしの場合
			// 全学生情報を取得
			students = sDao.filter(teacher.getSchool(), isAttend);
		}

		// レスポンス値をセット
		// リクエストに入学年度をセット
		request.setAttribute("f1", entYear);
		// リクエストにクラス番号をセット
		request.setAttribute("f2", classNum);
		// リクエストに学生リストをセット
		request.setAttribute("students", students);
		// リクエストにデータをセット
		request.setAttribute("class_num_set", list);
		request.setAttribute("ent_year_set", entYearSet);
		// JSPへフォワードする
		request.getRequestDispatcher("student_list.jsp").forward(request,  response);
	}
}