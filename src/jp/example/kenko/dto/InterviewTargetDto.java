package jp.example.kenko.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 面談の対象者一覧の1行。
 */
public class InterviewTargetDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 従業員番号 */
	private String empNo;
	/** 氏名 */
	private String empName;
	/** 部署名 */
	private String deptName;
	/** 受診日 */
	private Date checkupDate;
	/** 最後の面談日。まだなら null */
	private Date lastInterviewDate;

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

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public Date getCheckupDate() {
		return checkupDate;
	}

	public void setCheckupDate(Date checkupDate) {
		this.checkupDate = checkupDate;
	}

	public Date getLastInterviewDate() {
		return lastInterviewDate;
	}

	public void setLastInterviewDate(Date lastInterviewDate) {
		this.lastInterviewDate = lastInterviewDate;
	}
}
