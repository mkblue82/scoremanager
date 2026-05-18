// 作成：諸星/田元

package bean;

import java.util.HashMap;
import java.util.Map;

public class TestListSubject {
    private int entYear;
    private String studentNo;
    private String studentName;
    private String classNum;
    private Map<Integer, Integer> points;

    public TestListSubject() {
        this.points = new HashMap<>();
    }

    // entYearフィールドの値を取得する
    public int getEntYear() {
        return entYear;
    }

    // entYearフィールドの値を設定する
    public void setEntYear(int entYear) {
        this.entYear = entYear;
    }

    // studentNoフィールドの値を取得する
    public String getStudentNo() {
        return studentNo;
    }

    // studentNoフィールドの値を設定する
    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    // studentNameフィールドの値を取得する
    public String getStudentName() {
        return studentName;
    }

    // studentNameフィールドの値を設定する
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    // classNumフィールドの値を取得する
    public String getClassNum() {
        return classNum;
    }

    // classNumフィールドの値を設定する
    public void setClassNum(String classNum) {
        this.classNum = classNum;
    }

    // pointsフィールドの値を取得する
    public Map<Integer, Integer> getPoints() {
        return points;
    }

    // pointsフィールドの値を設定する
    public void setPoints(Map<Integer, Integer> points) {
        this.points = points;
    }

    // 指定キーの点数を文字列で取得
    public String getPoint(int key) {
        Integer value = points.get(key);
        return value != null ? value.toString() : "";
    }

    // 指定キーの点数を追加または更新
    public void putPoint(int key, int value) {
        this.points.put(key, value);
    }
}
