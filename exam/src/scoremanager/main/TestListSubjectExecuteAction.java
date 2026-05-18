// 作成：諸星/田元

package scoremanager.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.School;
import bean.Subject;
import bean.Teacher;
import bean.TestListSubject;
import dao.ClassNumDao;
import dao.SubjectDao;
import dao.TestListSubjectDao;
import tool.Action;

public class TestListSubjectExecuteAction extends Action {

    public void execute(HttpServletRequest req, HttpServletResponse res) throws Exception {
        TestListSubjectDao testListSubjectDao = new TestListSubjectDao();
        SubjectDao subjectDao = new SubjectDao();
        ClassNumDao classNumDao = new ClassNumDao();

        List<TestListSubject> testlist = null;
        Map<String, String> errors = new HashMap<>();

        Teacher teacher = (Teacher) req.getSession().getAttribute("user");
        School school = teacher.getSchool();

        // 入力値取得
        String entYearStr = req.getParameter("entYear");
        String classNum = req.getParameter("classNum");
        String subjectCd = req.getParameter("subjectCd");

        Integer entYear = null;
        if (entYearStr != null && !entYearStr.trim().isEmpty()) {
            try {
                entYear = Integer.parseInt(entYearStr.trim());
            } catch (NumberFormatException e) {
                // 無効な数値でも個別エラーは出さず、下でまとめて判定
            }
        }

        if (classNum != null) classNum = classNum.trim();
        if (classNum == null || classNum.isEmpty()) classNum = null;

        if (subjectCd != null) subjectCd = subjectCd.trim();
        if (subjectCd == null || subjectCd.isEmpty()) subjectCd = null;

        Subject subject = (subjectCd != null) ? subjectDao.get(subjectCd, school) : null;

        if (subject == null && subjectCd != null) {
            List<Subject> subjectlistForSearch = subjectDao.filter(school);
            for (Subject s : subjectlistForSearch) {
                if (subjectCd.equals(s.getCd())) {
                    subject = s;
                    break;
                }
            }
        }

        // 検索条件が1つでも欠けていた場合は、共通のエラーメッセージを表示
        if (entYear == null || classNum == null || subject == null) {
            errors.put("input", "入学年度とクラスと科目をすべて選択してください。");
        } else {
            // 正常な条件ならDB検索
            testlist = testListSubjectDao.filter(entYear, classNum, subject, school);
            if (testlist == null || testlist.isEmpty()) {
                errors.put("noData", "該当する学生情報が存在しませんでした。");
            }
        }

        // 画面用データ準備
        List<String> classlist = classNumDao.filter(school);
        List<Subject> subjectlist = subjectDao.filter(school);

        LocalDate today = LocalDate.now();
        int currentYear = today.getYear();
        List<Integer> entYearSet = new ArrayList<>();
        for (int i = currentYear - 10; i <= currentYear + 10; i++) {
            entYearSet.add(i);
        }

        // JSPへデータ送信
        if (subject != null) {
            req.setAttribute("subject_name", subject.getName());
        }

        req.setAttribute("entYearSet", entYearSet);
        req.setAttribute("cNumlist", classlist);
        req.setAttribute("list", subjectlist);

        req.setAttribute("entYear", entYearStr);
        req.setAttribute("classNum", classNum);
        req.setAttribute("subjectCd", subjectCd);

        req.setAttribute("testlist", testlist);
        req.setAttribute("errors", errors);

        req.getRequestDispatcher("test_list_subject.jsp").forward(req, res);
    }
}
