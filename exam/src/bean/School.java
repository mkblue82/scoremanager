// 作成：諸星

package bean;

public class School {
	private String cd;
	private String name;

	//	cdフィールドの値を取得するメソッド
	public String getCd(){
		return cd;
	}
	//	cdフィールドの値を設定するメソッド
	public void setCd(String cd){
		this.cd=cd;
	}

	//	nameフィールドの値を取得するメソッド
	public String getName(){
		return name;
	}
	//	nameフィールドの値を設定するメソッド
	public void setName(String name){
		this.name=name;
	}
}
