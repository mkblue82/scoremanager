// 作成：諸星

package scoremanager.main;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bean.Student;
import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.ClassNumDao;
import dao.StudentDao;
import dao.SubjectDao;
import dao.TestDao;
import tool.Action;

public class TestRegistAction extends Action {
    public void execute(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            // セッションからユーザーデータを取得
            HttpSession session = req.getSession();
            Teacher teacher = (Teacher) session.getAttribute("user");
            if (teacher == null) {
                // セッションが切れている場合はログイン画面へリダイレクト
                res.sendRedirect("Login.action");
                return;
            }

            // リクエストパラメータから検索条件を取得
            String entYearStr = req.getParameter("f1");
            String classNumParam = req.getParameter("f2");
            String subjectIdParam = req.getParameter("f3");
            String testNumStr = req.getParameter("f4");

            // 検索処理科初期表示かを判断
            boolean isSearch = (entYearStr!=null && !entYearStr.equals("0") &&
            			classNumParam!=null && !classNumParam.equals("0") &&
            			subjectIdParam!=null && !subjectIdParam.equals("0") &&
            			testNumStr!=null && !testNumStr.equals("0"));

            // ユーザーが所属している学校のクラスデータを取得
            ClassNumDao classNumDao = new ClassNumDao();
            List<String> classNumList = classNumDao.filter(teacher.getSchool());

            // ユーザーが所属している学校の科目データを取得
            SubjectDao subjectDao = new SubjectDao();
            List<Subject> subjectList = subjectDao.filter(teacher.getSchool());

            // 科目IDと名前のマップを作製
            Map<String, String> subjectMap = new HashMap<>();
            for (Subject subject : subjectList){
            	subjectMap.put(subject.getCd(), subject.getName());
            }

            // テスト回数の選択肢を生成
            List<Integer> countList = new ArrayList<>();
            for (int i=1; i<=2; i++){
            	countList.add(i);
            }

            // 入学年度の選択肢を生成(現在年から過去5年分)
            java.time.LocalDate now = java.time.LocalDate.now();
            int currentYear = now.getYear();
            List<Integer> yearList = new ArrayList<>();
            for (int i=0; i<5; i++){
            	yearList.add(currentYear - i);
            }

            // リクエスト属性にデータを設定
            req.setAttribute("classNumList", classNumList);
            req.setAttribute("subjectList", subjectList);
            req.setAttribute("count_set", countList);
            req.setAttribute("yearList", yearList);

            // 検索条件が指定されている場合は検索処理を実行
            if (isSearch){
            	try{
            		// 検索条件を変換
            		int entYear = Integer.parseInt(entYearStr);
            		int testNum = Integer.parseInt(testNumStr);

            		// 科目情報を取得
            		Subject subject = null;
            		for (Subject s : subjectList){
            			if (s.getCd().equals(subjectIdParam)){
            				subject = s;
            				break;
            			}
            		}

            		if (subject==null){
            			req.setAttribute("error", "指定された科目が見つかりません。");
            			req.getRequestDispatcher("/scoremanager/main/test_regist.jsp").forward(req, res);
            			return;
            		}

            		// 科目名を設定
            		req.setAttribute("subjectName", subject.getName());

            		// 対象の学生リストを取得
            		StudentDao studentDao = new StudentDao();
            		List<Student> students = null;

            		// クラス番号が指定されている場合はクラス番号も条件に含める
            		if (classNumParam!=null && !classNumParam.equals("0")){
            			students = studentDao.filter(teacher.getSchool(), entYear, classNumParam, true);
            		} else {
            			students = studentDao.filter(teacher.getSchool(), entYear, true);
            		}

            		// テスト情報を取得(存在する場合)
            		TestDao testDao = new TestDao();
            		List<Test> tests = testDao.filter(entYear, classNumParam, subject, testNum, teacher.getSchool());

            		// 学生ごとの点数マップを作成
            		Map<String, Integer> scoreMap = new HashMap<>();
            		for (Test test : tests){
            			scoreMap.put(test.getStudent().getNo(), test.getPoint());
            		}

            		// リクエスト属性に検索結果を設定
            		req.setAttribute("students", students);
            		req.setAttribute("scoreMap", scoreMap);
            		req.setAttribute("f1", entYearStr);
            		req.setAttribute("f2", classNumParam);
            		req.setAttribute("f3", subjectIdParam);
            		req.setAttribute("f4", testNumStr);
            	} catch(Exception e){
            		// 例外が発生した場合はエラーメッセージを設定
            		e.printStackTrace();
            		req.getRequestDispatcher("error.jsp").forward(req, res);;
            	}
            }

            // 成績登録画面に遷移
            req.getRequestDispatcher("/scoremanager/main/test_regist.jsp").forward(req, res);
        } catch(Exception e){
        	e.printStackTrace();
        	req.getRequestDispatcher("error.jsp").forward(req, res);
        }
    }
}