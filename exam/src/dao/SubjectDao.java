// 作成：大島/田元

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Subject;

public class SubjectDao extends Dao {

	public Subject get(String cd, School school) throws Exception {
		Subject subject = new Subject();
		Connection connection = getConnection();
		PreparedStatement st = null;

		try {
			st = connection.prepareStatement("SELECT * FROM subject WHERE cd = ? AND school_cd = ?");
			st.setString(1, cd);
			st.setString(2, school.getCd());
			ResultSet resultSet = st.executeQuery();

			if (resultSet.next()) {
				subject.setCd(resultSet.getString("cd"));
				subject.setName(resultSet.getString("name"));
				subject.setSchool(school);
			} else {
				subject = null;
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
				} catch (SQLException sqle){
					throw sqle;
				}
			}
		}
		return subject;
	}

	public List<Subject> filter(School school) throws Exception {
		List<Subject> list = new ArrayList<>();
		Connection con = getConnection();
		PreparedStatement st = null;
		try{
			st = con.prepareStatement("SELECT * FROM subject WHERE school_cd = ?");
			st.setString(1, school.getCd());
			ResultSet rs = st.executeQuery();

			while (rs.next()) {
				Subject subject = new Subject();
				subject.setCd(rs.getString("cd"));
				subject.setName(rs.getString("name"));
				subject.setSchool(school);
				list.add(subject);
			}
		} catch (Exception e) {
			throw e;
		} finally {
			// プリペアードステートメントを閉じる
			if (st != null) {
				try {
					st.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
			// コネクションを閉じる
			if (con != null) {
				try {
					con.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
		}

		return list;
	}

	public boolean save(Subject subject) throws Exception {
		Connection con = getConnection();
		PreparedStatement st = null;
		int count = 0;

		try {
			// 既存の科目データがあるか確認
			Subject old = get(subject.getCd(), subject.getSchool());

			if (old == null) {
				// INSERT（新規追加）
				st = con.prepareStatement("INSERT INTO subject (cd, name, school_cd) VALUES (?, ?, ?)");
				st.setString(1, subject.getCd());
				st.setString(2, subject.getName());
				st.setString(3, subject.getSchool().getCd());
			} else {
				// UPDATE（既存レコードの更新）
				st = con.prepareStatement("UPDATE subject SET name = ? WHERE cd = ? AND school_cd = ?");
				st.setString(1, subject.getName());
				st.setString(2, subject.getCd());
				st.setString(3, subject.getSchool().getCd());
			}

			count = st.executeUpdate();
		} catch (Exception e) {
			throw e;
		} finally {
			if (st != null) try { st.close(); } catch (SQLException sqle) { throw sqle; }
			if (con != null) try { con.close(); } catch (SQLException sqle) { throw sqle; }
		}

		return count > 0;
	}


	public boolean delete(Subject subject) throws Exception {
		Connection con = getConnection();
		PreparedStatement st = null;
		try{
			PreparedStatement sta = con.prepareStatement("DELETE FROM subject WHERE cd = ? AND school_cd = ?");
			sta.setString(1, subject.getCd());
			sta.setString(2, subject.getSchool().getCd());
			int result = sta.executeUpdate();
			return result > 0;
		} catch (Exception e) {
			throw e;
		} finally {
			// プリペアードステートメントを閉じる
			if (st != null) {
				try {
					st.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
			// コネクションを閉じる
			if (con != null) {
				try {
					con.close();
				} catch (SQLException sqle) {
					throw sqle;
				}
			}
		}
	}
}
