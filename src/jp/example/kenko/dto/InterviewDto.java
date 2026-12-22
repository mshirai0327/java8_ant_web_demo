package jp.example.kenko.dto;

import java.io.Serializable;
import java.sql.Date;

/**
 * 産業医面談の記録。
 */
public class InterviewDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 従業員番号 */
	private String empNo;
	/** 面談日 */
	private Date interviewDate;
	/** 面談理由区分 */
	private String reasonKbn;
	/** 面談理由 */
	private String reasonName;
	/** 就業区分 */
	private String workKbn;
	/** 就業区分の名称 */
	private String workName;
	/** 所見 */
	private String memo;
	/** 登録者 */
	private String createdBy;

	public String getEmpNo() {
		return empNo;
	}

	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}

	public Date getInterviewDate() {
		return interviewDate;
	}

	public void setInterviewDate(Date interviewDate) {
		this.interviewDate = interviewDate;
	}

	public String getReasonKbn() {
		return reasonKbn;
	}

	public void setReasonKbn(String reasonKbn) {
		this.reasonKbn = reasonKbn;
	}

	public String getReasonName() {
		return reasonName;
	}

	public void setReasonName(String reasonName) {
		this.reasonName = reasonName;
	}

	public String getWorkKbn() {
		return workKbn;
	}

	public void setWorkKbn(String workKbn) {
		this.workKbn = workKbn;
	}

	public String getWorkName() {
		return workName;
	}

	public void setWorkName(String workName) {
		this.workName = workName;
	}

	public String getMemo() {
		return memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
}
