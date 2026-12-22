package jp.example.kenko.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 健診一覧の1行。未受診の人は受診日と判定が null。
 */
public class CheckupListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 従業員番号 */
	private String empNo;
	/** 氏名 */
	private String empName;
	/** 部署名 */
	private String deptName;
	/** 受診日 */
	private Date checkupDate;
	/** 判定区分 */
	private String judgeKbn;
	/** 判定名 */
	private String judgeName;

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

	public String getJudgeKbn() {
		return judgeKbn;
	}

	public void setJudgeKbn(String judgeKbn) {
		this.judgeKbn = judgeKbn;
	}

	public String getJudgeName() {
		return judgeName;
	}

	public void setJudgeName(String judgeName) {
		this.judgeName = judgeName;
	}
}
