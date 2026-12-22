package jp.example.kenko.dto;

import java.io.Serializable;

/**
 * システムの利用者。
 */
public class UserDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** ユーザーID */
	private String userId;
	/** 氏名 */
	private String userName;
	/** 権限区分 */
	private String roleKbn;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getRoleKbn() {
		return roleKbn;
	}

	public void setRoleKbn(String roleKbn) {
		this.roleKbn = roleKbn;
	}
}
