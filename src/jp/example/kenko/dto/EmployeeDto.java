package jp.example.kenko.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 従業員。
 */
public class EmployeeDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 従業員番号 */
	private String empNo;
	/** 氏名 */
	private String empName;
	/** 氏名カナ */
	private String empKana;
	/** 性別区分 */
	private String genderKbn;
	/** 生年月日 */
	private Date birthDate;
	/** 部署コード */
	private String deptCd;
	/** 部署名 */
	private String deptName;
	/** 入社日 */
	private Date hireDate;
	/** 退職日。在籍中は null */
	private Date retireDate;
	/** 更新回数 */
	private int version;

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

	public Date getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(Date birthDate) {
		this.birthDate = birthDate;
	}

	public String getDeptCd() {
		return deptCd;
	}

	public void setDeptCd(String deptCd) {
		this.deptCd = deptCd;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public Date getHireDate() {
		return hireDate;
	}

	public void setHireDate(Date hireDate) {
		this.hireDate = hireDate;
	}

	public Date getRetireDate() {
		return retireDate;
	}

	public void setRetireDate(Date retireDate) {
		this.retireDate = retireDate;
	}

	public int getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	}
}
