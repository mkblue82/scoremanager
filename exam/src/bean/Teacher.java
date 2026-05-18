// 作成：大島/田元

package bean;

public class Teacher extends User{

	private String id;
	private String password;
	private String name;
	private School school;

	//	idフィールドの値を取得する
	public String getId(){
		return id;
	}
	//	idフィールドの値を設定する
	public void setId(String id){
		this.id=id;
	}

	//	passwordフィールドの値を取得する
	public String getPassword(){
		return password;
	}
	//	passwordフィールドの値を設定する
	public void setPassword(String password){
		this.password=password;
	}

	//	nameフィールド(教師名)の値を取得する
	public String getName(){
		return name;
	}
	//	nameフィールドの値を設定する
	public void setName(String name){
		this.name=name;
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
