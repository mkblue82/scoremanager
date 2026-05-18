// 作成：諸星

package bean;

public class Student {

	private String no;
	private String name;
	private int entYear;
	private String classNum;
	private boolean isAttend;
	private School school;

	//	noフィールド(学生番号)の値を取得する
	public String getNo(){
		return no;
	}
	//	noフィールドの値を設定する
	public void setNo(String no){
		this.no=no;
	}

	//	nameフィールド(学生氏名)の値を取得する
	public String getName(){
		return name;
	}
	//	nameフィールド値を設定する
	public void setName(String name){
		this.name=name;
	}

	//	entYearフィールド(入学年度)の値を取得する
	public int getEntYear(){
		return entYear;
	}
	//	entYearフィールドの値を設定する
	public void setEntYear(int entYear){
		this.entYear=entYear;
	}

	//	classNumフィールド(クラス番号)の値を取得する
	public String getClassNum(){
		return classNum;
	}
	//	classNumフィールドの値を設定する
	public void setClassNum(String classNum){
		this.classNum=classNum;
	}

	//	isAttendフィールド(在学中)の値を取得する
	public boolean isAttend(){
		return isAttend;
	}
	//	isAttendフィールドの値を設定する
	public void setAttend(boolean isAttend){
		this.isAttend=isAttend;
	}

	//	schoolフィールド(所属学校)の値を取得する
	public School getSchool(){
		return school;
	}
	//	schoolフィールドの値を設定する
	public void setSchool(School school){
		this.school=school;
	}
}
