// 作成：諸星

package bean;

public class TestListStudent {
	private String subjectName;
	private String subjectCd;
	private int num;
	private int point;

	// subjectNameフィールドの値を取得する
	public String getSubjectName(){
		return subjectName;
	}

	// subjectNameフィールドの値を設定する
	public void setSubjectName(String subjectName){
		this.subjectName=subjectName;
	}

	// subjectCdフィールドの値を取得する
	public String getSubjectCd(){
		return subjectCd;
	}

	// subjectCdフィールドの値を設定する
	public void setSubjectCd(String subjectCd){
		this.subjectCd=subjectCd;
	}

	// numフィールドの値を取得する
	public int getNum(){
		return num;
	}

	// numフィールドの値を設定する
	public void setNum(int num){
		this.num=num;
	}

	// pointフィールドの値を取得する
	public int getPoint(){
		return point;
	}

	// pointフィールドの値を設定する
	public void setPoint(int point){
		this.point=point;
	}
}
