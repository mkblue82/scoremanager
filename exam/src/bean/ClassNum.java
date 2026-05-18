// 作成：大島/田元

package bean;

public class ClassNum implements java.io.Serializable{
	private String class_num;
	private School school;

	//	schoolフィールドの値を取得するメソッド
	public School getSchool(){
		return school;
	}
	//	schoolフィールドに値を設定するメソッド
	public void setSchool(School school){
		this.school=school;
	}

	//	class_numフィールドの値を取得するメソッド
	public String getClass_num(){
		return class_num;
	}
	//	class_numフィールドの値を設定するメソッド
	public void setClass_num(String class_num){
		this.class_num=class_num;
	}
}
