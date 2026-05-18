// 作成：諸星

package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.Student;
import bean.TestListStudent;
public class TestListStudentDao extends Dao {
    // フィールド
    private String baseSql = "select s.name as subject_name, s.cd as subject_cd, " +
                            "t.no as test_no, t.point as point " +
                            "from test t " +
                            "join subject s on t.subject_cd = s.cd and t.school_cd = s.school_cd " +
                            "where t.student_no = ? " +
                            "and t.school_cd = ? " +
                            "order by s.name, t.no";

    private List<TestListStudent> postFilter(ResultSet rset) throws SQLException {
        List<TestListStudent> testListStudents = new ArrayList<>();
        try {
            while (rset.next()) {
                TestListStudent testListStudent = new TestListStudent();
                testListStudent.setSubjectName(rset.getString("subject_name"));
                testListStudent.setSubjectCd(rset.getString("subject_cd"));
                testListStudent.setNum(rset.getInt("test_no"));
                testListStudent.setPoint(rset.getInt("point"));
                // リストに追加
                testListStudents.add(testListStudent);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return testListStudents;
    }

    // 学生情報でフィルタリングするメソッド
    public List<TestListStudent> filter(Student student) {
        List<TestListStudent> results = new ArrayList<>();
        Connection con = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
        	// パラメータのデバッグ出力
            System.out.println("検索条件 - 学生番号: " + student.getNo());
            System.out.println("検索条件 - 学校コード: " + student.getSchool().getCd());

            // DB接続
            con = getConnection();

            // SQLの直接出力b
            String sql = baseSql.replace("?", "'" + student.getNo() + "'")
            					.replace("?", "'" + student.getSchool().getCd() + "'");
            System.out.println("実行するSQL:" + sql);

            stmt = con.prepareStatement(baseSql);
            stmt.setString(1, student.getNo());
            stmt.setString(2, student.getSchool().getCd());

            // SQLの実行
            rs = stmt.executeQuery();

            // 結果確認
            System.out.println("SQLの実行結果:" + (rs!=null ? "取得成功" : "取得失敗"));

            // 結果の処理
            results = postFilter(rs);

            // 結果件数
            System.out.println("取得した成績データ数: " + results.size());
        } catch (Exception e) {
        	System.out.println("例外発生:" + e.getMessage());
            e.printStackTrace();
        } finally {
            // リソースのクローズ
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return results;
    }
}