// 作成：大島/田元

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import bean.School;

public class SchoolDao extends Dao{

	public School get(String cd) throws Exception {
		School school =null;

		Connection con=getConnection();

		PreparedStatement st;
		st=con.prepareStatement(
				"SELECT * FROM school WHERE cd = ?");
		st.setString(1, cd);
		ResultSet rs=st.executeQuery();

		if (rs.next()) {
			school = new School();
			school.setCd(rs.getString("cd"));
			school.setName(rs.getString("name"));
		}

		rs.close();
		st.close();
		con.close();

		return school;

	}
}
