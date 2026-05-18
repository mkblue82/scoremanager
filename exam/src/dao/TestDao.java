// 作成：諸星/田元

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;
import bean.Subject;
import bean.Test;

public class TestDao extends Dao {
    private String baseSql = "select t.*, s.name from test t join student s on t.student_id = s.no ";

    // 特定の生徒、科目、学校、テスト回数に対応するテスト情報を取得する
    public Test get(Student student, Subject subject, School school, int no) throws Exception {
        Test test = null;
        Connection connection = getConnection();
        PreparedStatement st = null;

        try {
            st = connection.prepareStatement(
                    baseSql + " where student_id = ? and subject_cd = ? and school_cd = ? and no = ?");
            st.setString(1, student.getNo());
            st.setString(2, subject.getCd());
            st.setString(3, school.getCd());
            st.setInt(4, no);

            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                test = new Test();
                test.setStudent(student);
                test.setSubject(subject);
                test.setSchool(school);
                test.setNo(rs.getInt("no"));
                test.setClassNum(rs.getString("class_num"));
                test.setPoint(rs.getInt("point"));
            }
        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            }
        }

        return test;
    }

    // 結果セットからテスト情報リストを作成する
    private List<Test> postFilter(ResultSet rSet, School school) throws Exception {
        List<Test> list = new ArrayList<>();

        try {
            while (rSet.next()) {
                Test test = new Test();

                // 学生情報を取得
                Student student = new Student();
                student.setNo(rSet.getString("student_no"));

                // 科目情報を取得
                SubjectDao subjectDao = new SubjectDao();
                Subject subject = subjectDao.get(rSet.getString("subject_cd"), school);

                // テスト情報を設定
                test.setStudent(student);
                test.setSubject(subject);
                test.setSchool(school);
                test.setNo(rSet.getInt("no"));
                test.setClassNum(rSet.getString("class_num"));
                test.setPoint(rSet.getInt("point"));

                list.add(test);
            }
        } catch (Exception e) {
            throw e;
        }
        return list;
    }

    public List<Test> filter(int entYear, String classNum, Subject subject, int num, School school) throws Exception {
        List<Test> list = new ArrayList<>();

        try {
            // 学生リストを取得する代わりに、直接テスト情報を検索
            Connection connection = getConnection();
            PreparedStatement st = null;

            try {
                // 単純なクエリに変更
                String sql = "SELECT * FROM test WHERE subject_cd = ? AND no = ? AND school_cd = ?";
                st = connection.prepareStatement(sql);
                st.setString(1, subject.getCd());
                st.setInt(2, num);
                st.setString(3, school.getCd());

                ResultSet rs = st.executeQuery();

                // postFilterを使用して結果を処理
                List<Test> allTests = postFilter(rs, school);
                rs.close();
                st.close();

                // 入学年度とクラスでフィルタリング（学生情報を使用）
                for (Test test : allTests) {
                    // 各テストの学生情報を取得
                    Student student = test.getStudent();

                    // 学生の詳細情報をデータベースから取得
                    if (student != null) {
                        StudentDao studentDao = new StudentDao();
                        Student fullStudent = studentDao.get(student.getNo());

                        // 入学年度とクラスが一致する場合のみリストに追加
                        if (fullStudent != null &&
                            fullStudent.getEntYear() == entYear &&
                            fullStudent.getClassNum().equals(classNum)) {

                            // 完全な学生情報でテストを更新
                            test.setStudent(fullStudent);
                            list.add(test);
                        }
                    }
                }
            } finally {
                if (connection != null) {
                    connection.close();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        return list;
    }

    public boolean save(List<Test> list) throws Exception {
        Connection connection = getConnection();
        boolean result = true;

        try {
            // トランザクション開始
            connection.setAutoCommit(false);

            // 各テスト情報を保存
            for (Test test : list) {
                if (!save(test, connection)) {
                    result = false;
                    break;
                }
            }

            // コミットまたはロールバック
            if (result) {
                connection.commit();
            } else {
                connection.rollback();
            }
        } catch (Exception e) {
            try {
                connection.rollback();
            } catch (SQLException sqle) {
                // ロールバック失敗のログ記録
                sqle.printStackTrace();
            }
            throw e;
        } finally {
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            }
        }
        return result;
    }

    private boolean save(Test test, Connection connection) throws Exception {
        PreparedStatement st = null;
        boolean exists = false;

        try {
            // テスト情報が既に存在するか確認
            st = connection.prepareStatement(
                    "select * from test where student_no = ? and subject_cd = ? and no = ? and school_cd = ?");
            st.setString(1, test.getStudent().getNo());
            st.setString(2, test.getSubject().getCd());
            st.setInt(3, test.getNo());
            st.setString(4, test.getSchool().getCd());

            ResultSet rs = st.executeQuery();
            exists = rs.next();
            rs.close();

            // ステートメントを閉じる
            st.close();

            // 存在する場合は更新、そうでなければ挿入
            if (exists) {
                st = connection.prepareStatement(
                        "update test set point = ? where student_no = ? and subject_cd = ? and no = ? and school_cd = ?");
                st.setInt(1, test.getPoint());
                st.setString(2, test.getStudent().getNo());
                st.setString(3, test.getSubject().getCd());
                st.setInt(4, test.getNo());
                st.setString(5, test.getSchool().getCd());
            } else {
                st = connection.prepareStatement(
                        "insert into test(student_no, subject_cd, no, class_num, school_cd, point) values (?,?,?,?,?,?)");
                st.setString(1, test.getStudent().getNo());
                st.setString(2, test.getSubject().getCd());
                st.setInt(3, test.getNo());
                st.setString(4, test.getClassNum());
                st.setString(5, test.getSchool().getCd());
                st.setInt(6, test.getPoint());
            }

            int count = st.executeUpdate();
            return count > 0;

        } catch (Exception e) {
            throw e;
        } finally {
            if (st != null && !st.isClosed()) {
                try {
                    st.close();
                } catch (SQLException sqle) {
                    throw sqle;
                }
            }
        }
    }
}