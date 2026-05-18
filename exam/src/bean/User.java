// 作成：大島/田元

package bean;

public class User implements java.io.Serializable{

	private boolean isAuthenticated;

	public User() {
		this.isAuthenticated =false;
	}

	public boolean isAuthenticated() {
		return isAuthenticated;
	}

	public void setAuthenticated(boolean isAuthenticated) {
		this.isAuthenticated = isAuthenticated;
	}


}
