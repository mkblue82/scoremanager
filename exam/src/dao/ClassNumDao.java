// 作成：大島/田元

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bean.ClassNum;
import bean.School;

public class ClassNumDao extends Dao{
	// クラス番号と学校からクラス情報を取得するメソッド
	public ClassNum get(String class_num, School school) throws Exception{
		ClassNum classNum = null;
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet rs = null;

		try{
			connection = getConnection();
			statement = connection.prepareStatement(
					"select * from class_num where class_num = ? and school_cd = ?");
			statement.setString(1, class_num);
			statement.setString(2, school.getCd());

			rs = statement.executeQuery();

			if (rs.next()){
				// 結果が存在する場合、ClassNumオブジェクトを作成
				classNum = new ClassNum();
				classNum.setClass_num(rs.getString("class_num"));
				classNum.setSchool(school);
			}
		} catch (Exception e){
			throw e;
		} finally {
			// リソースを閉じる
			if (rs!=null) try {rs.close();} catch(SQLException e) {throw e;}
			if (statement!=null) try {statement.close();} catch (SQLException e) {throw e;}
			if (connection!=null) try {connection.close();} catch (SQLException e) {throw e;}
		}

		return classNum;
	}

	//	特定の学校に所属するすべてのクラス番号を取得するメソッド
	public List<String> filter(School school) throws Exception{
		List<String> list = new ArrayList<>();
		Connection connection = null;
		PreparedStatement statement = null;
		ResultSet rs = null;

		try{
			connection = getConnection();
			statement = connection.prepareStatement(
					"select class_num from class_num where school_cd = ? order by class_num");
			statement.setString(1, school.getCd());

			rs = statement.executeQuery();

			while(rs.next()){
				// 結果を順番にリストに追加
				list.add(rs.getString("class_num"));
			}
		} catch(Exception e){
			throw e;
		} finally {
			// リソースを閉じる
			if (rs!=null) try {rs.close();} catch(SQLException e) {throw e;}
			if (statement!=null) try {statement.close();} catch(SQLException e) {throw e;}
			if (connection!=null) try{connection.close();} catch(SQLException e) {throw e;}
		}

		return list;

	}

	// クラス情報を保存するメソッド
	public boolean save(ClassNum classNum) throws Exception{
		Connection connection = null;
		PreparedStatement statement = null;
		int count = 0;

		try {
			connection = getConnection();
			// 既存のデータを確認
			ClassNum existingClass = get(classNum.getClass_num(), classNum.getSchool());

			if (existingClass==null){
				// 存在しない場合は挿入
				statement = connection.prepareStatement(
						"insert into class_num(class_num, school_cd) values (?,?)");
				statement.setString(1, classNum.getClass_num());
				statement.setString(2, classNum.getSchool().getCd());
			} else {
				// 存在する場合は更新
				statement = connection.prepareStatement(
						"update class_num set school_cd = ? where class_num = ?");
				statement.setString(1, classNum.getSchool().getCd());
				statement.setString(2, classNum.getClass_num());
			}

			count = statement.executeUpdate();
		} catch(Exception e){
			throw e;
		} finally {
			// リソースを閉じる
			if (statement!=null) try {statement.close();} catch(SQLException e) {throw e;}
			if (connection!=null) try {connection.close();} catch(SQLException e) {throw e;}
		}

		return count > 0;

	}

	// クラス番号を変更して保存するメソッド
	public boolean save(ClassNum classNum, String newClassNum) throws Exception{
		Connection connection = null;
		PreparedStatement statement = null;
		int count = 0;

		try {
			connection = getConnection();
			connection.setAutoCommit(false); // トランザクション

			// クラス番号の更新
			statement = connection.prepareStatement(
					"update class_num set class_num = ? where class_num = ? and school_cd = ?");
			statement.setString(1, newClassNum);
			statement.setString(2, classNum.getClass_num());
			statement.setString(3, classNum.getSchool().getCd());

			count = statement.executeUpdate();

			// 関連テーブルの更新
			if (count>0){
				statement.close();
				statement = connection.prepareStatement(
						"update student set class_num = ? where class_num = ? and school_cd = ?");
				statement.setString(1, newClassNum);
				statement.setString(2, classNum.getClass_num());
				statement.setString(3, classNum.getSchool().getCd());

				statement.executeUpdate();
			}

			connection.commit(); // トランザクションのコミット
		} catch (Exception e){
			throw e;
		} finally {
			// リソースを閉じる
			if (statement!=null) try{statement.close();} catch(SQLException e) {throw e;}
			if (connection!=null){
				try{
					connection.setAutoCommit(true); // オートコミットを元に戻す
					connection.close();
				} catch(SQLException e){
					throw e;
				}
			}
		}

		return count>0;
	}

	// クラス情報を削除するメソッド
	public boolean delete(ClassNum classNum) throws Exception {
		Connection connection = null;
		PreparedStatement statement = null;
		int count = 0;

		try {
			connection = getConnection();

			statement = connection.prepareStatement(
				"delete from class_num where class_num = ? and school_cd = ?");
			statement.setString(1, classNum.getClass_num());
			statement.setString(2, classNum.getSchool().getCd());

			count = statement.executeUpdate();

		} catch (Exception e) {
			throw e;
		} finally {
			if (statement != null) try { statement.close(); } catch(SQLException e) { throw e; }
			if (connection != null) try { connection.close(); } catch(SQLException e) { throw e; }
		}

		return count > 0;
	}
}