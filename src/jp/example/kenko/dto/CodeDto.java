package jp.example.kenko.dto;

import java.io.Serializable;

/**
 * コードマスタの1件（部署のプルダウンにも使う）。
 */
public class CodeDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 値 */
	private String value;
	/** 名称 */
	private String name;

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
