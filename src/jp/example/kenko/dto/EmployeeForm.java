package jp.example.kenko.dto;

import java.io.Serializable;

/**
 * 従業員の入力内容。画面の値をそのまま持つので、すべて文字列。
 */
public class EmployeeForm implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 従業員番号 */
	private String empNo = "";
	/** 氏名 */
	private String empName = "";
	/** 氏名カナ */
	private String empKana = "";
	/** 性別区分 */
	private String genderKbn = "";
	/** 生年月日 */
	private String birthDate = "";
	/** 部署コード */
	private String deptCd = "";
	/** 入社日 */
	private String hireDate = "";
	/** 退職日 */
	private String retireDate = "";
	/** 更新回数。新規登録なら空 */
	private String version = "";

	/** 新規登録なら true */
	public boolean isNew() {
		return version.isEmpty();
	}

	public String getEmpNo() {
		return empNo;
	}

	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpKana() {
		return empKana;
	}

	public void setEmpKana(String empKana) {
		this.empKana = empKana;
	}

	public String getGenderKbn() {
		return genderKbn;
	}

	public void setGenderKbn(String genderKbn) {
		this.genderKbn = genderKbn;
	}

	public String getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(String birthDate) {
		this.birthDate = birthDate;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getHireDate() {
		return hireDate;
	}

	public void setHireDate(String hireDate) {
		this.hireDate = hireDate;
	}

	public String getRetireDate() {
		return retireDate;
	}

	public void setRetireDate(String retireDate) {
		this.retireDate = retireDate;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}
}
