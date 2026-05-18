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

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Teacher;
import bean.Test;
import dao.SubjectDao;
import dao.TestDao;
import tool.Action;

public class TestRegistExecuteAction extends Action {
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

            // リクエストパラメータから入力値を取得
            String entYearStr = req.getParameter("entYear");
            String classNum = req.getParameter("classNum");
            String subjectIdStr = req.getParameter("subjectId");
            String testNumStr = req.getParameter("testNum");

            // 入力値チェック
            Map<String, String> errors = new HashMap<>();
            if (entYearStr == null || entYearStr.trim().isEmpty()) {
                errors.put("entYear", "入学年度を選択してください。");
            }
            if (classNum == null || classNum.trim().isEmpty()) {
                errors.put("classNum", "クラスを選択してください。");
            }
            if (subjectIdStr == null || subjectIdStr.trim().isEmpty()) {
                errors.put("subjectId", "科目を選択してください。");
            }
            if (testNumStr == null || testNumStr.trim().isEmpty()) {
                errors.put("testNum", "回数を選択してください。");
            }

            // エラーがある場合は元の画面に戻る
            if (!errors.isEmpty()) {
                req.setAttribute("errors", errors);
                // 検索画面に戻す
                req.getRequestDispatcher("TestRegist.action").forward(req, res);
                return;
            }

            // 入力値を変換
            int testNum = Integer.parseInt(testNumStr);

            // 学校情報を取得
            School school = teacher.getSchool();

            // 科目情報を取得
            SubjectDao subjectDao = new SubjectDao();
            Subject subject = subjectDao.get(subjectIdStr, school);

            if (subject == null) {
                errors.put("subjectId", "指定された科目が見つかりません。");
                req.setAttribute("errors", errors);
                req.getRequestDispatcher("TestRegist.action").forward(req, res);
                return;
            }

            // テスト情報のリストを作成
            List<Test> testList = new ArrayList<>();
            Map<String, String> errorsMap = new HashMap<>();

            // リクエストのパラメータ名を取得
            Map<String, String[]> parameterMap = req.getParameterMap();

            // 各学生の成績を処理
            for (String paramName : parameterMap.keySet()) {
                if (paramName.startsWith("scoreMap[") && paramName.endsWith("]")) {
                    // 学生番号を取得
                    String studentNo = paramName.substring(9, paramName.length() - 1);
                    String[] values = parameterMap.get(paramName);

                    if (values != null && values.length > 0) {
                        String scoreStr = values[0];

                        // 空欄の場合はスキップ（必須でない場合）
                        if (scoreStr.trim().isEmpty()) {
                            continue;
                        }

                        try {
                            int point = Integer.parseInt(scoreStr);

                            // 点数の範囲チェック（0〜100点）
                            if (point < 0 || point > 100) {
                                errorsMap.put(studentNo, "0〜100の範囲で入力してください。");
                                continue;
                            }

                            // 学生情報を作成
                            Student student = new Student();
                            student.setNo(studentNo);
                            student.setSchool(school);

                            // テストオブジェクトを作成
                            Test test = new Test();
                            test.setStudent(student);
                            test.setClassNum(classNum);
                            test.setSubject(subject);
                            test.setSchool(school);
                            test.setNo(testNum);
                            test.setPoint(point);

                            testList.add(test);
                        } catch (NumberFormatException e) {
                            errorsMap.put(studentNo, "点数は数値で入力してください。");
                        }
                    }
                }
            }

            // 入力エラーがある場合は元の画面に戻る
            if (!errorsMap.isEmpty()) {
                req.setAttribute("errorsMap", errorsMap);

                // 検索条件を再設定
                req.setAttribute("f1", entYearStr);
                req.setAttribute("f2", classNum);
                req.setAttribute("f3", subjectIdStr);
                req.setAttribute("f4", testNumStr);

                req.getRequestDispatcher("TestRegist.action").forward(req, res);
                return;
            }

            // テスト情報をDBに登録
            TestDao testDao = new TestDao();
            boolean result = false;

            if (!testList.isEmpty()) {
                result = testDao.save(testList);
            } else {
                // 入力データがない場合は成功としておく
                result = true;
            }

            if (!result) {
                req.setAttribute("error", "テスト情報の登録に失敗しました。");

                // 検索条件を再設定
                req.setAttribute("f1", entYearStr);
                req.setAttribute("f2", classNum);
                req.setAttribute("f3", subjectIdStr);
                req.setAttribute("f4", testNumStr);

                req.getRequestDispatcher("TestRegist.action").forward(req, res);
                return;
            }

            // 登録成功の場合は完了画面へ遷移
            req.setAttribute("message", "テスト情報を登録しました。");
            req.getRequestDispatcher("test_regist_done.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("error", "システムエラーが発生しました。");
            req.getRequestDispatcher("Error.jsp").forward(req, res);
        }
    }
}