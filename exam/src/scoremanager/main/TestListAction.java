// 作成：諸星/田元

package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Subject;
import bean.Teacher;
import dao.ClassNumDao;
import dao.SubjectDao;
import tool.Action;

public class TestListAction extends Action {


	public void execute(HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		HttpSession session =req.getSession();
		Teacher teacher =(Teacher)session.getAttribute("user");

		ClassNumDao cNumDao = new ClassNumDao();
		SubjectDao subDao = new SubjectDao();

		LocalDate todaysDate = LocalDate.now();
		int year = todaysDate.getYear();

		//ログインユーザーの学校コードを元に、クラス番号の一覧を取得
		List<String>classlist = cNumDao.filter(teacher.getSchool());

		//ログインユーザーの学校コードを元に、科目の一覧を取得
		List<Subject>subjectlist = subDao.filter(teacher.getSchool());

		//入学年度一覧
		List<Integer>entYearSet = new ArrayList<>();
		for (int i =year - 10; i < year + 11; i++){
			entYearSet.add(i);
		}

		req.setAttribute("cNumlist", classlist);
		req.setAttribute("entYearSet", entYearSet);
		req.setAttribute("list", subjectlist);

		req.getRequestDispatcher("test_list.jsp").forward(req, res);
	}
}