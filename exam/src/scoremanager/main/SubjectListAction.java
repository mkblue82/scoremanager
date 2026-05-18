// 作成：田元

package scoremanager.main;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Subject;
import bean.Teacher;
import dao.SubjectDao;
import tool.Action;

// 科目の一覧を習得するためのアクション
public class SubjectListAction extends Action{
	public void execute(
			HttpServletRequest request, HttpServletResponse response
	) throws Exception{

		// セッションからユーザー情報(教師)を取得
		HttpSession session=request.getSession();
		Teacher teacher =(Teacher)session.getAttribute("user");



		// 科目情報を取得
		SubjectDao dao =new SubjectDao();
		List<Subject> subjectList = dao.filter(teacher.getSchool());


		// 科目情報をリクエストに設定
		request.setAttribute("subjectList", subjectList);

		// JSPへフォワード
		request.getRequestDispatcher("subject_list.jsp").forward(request,  response);
	}

}
