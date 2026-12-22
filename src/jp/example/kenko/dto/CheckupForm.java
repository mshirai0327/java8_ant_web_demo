package jp.example.kenko.dto;

import java.io.Serializable;

/**
 * 健診結果の入力内容。画面の値をそのまま持つので、すべて文字列。
 */
public class CheckupForm implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 従業員番号 */
	private String empNo = "";
	/** 氏名（表示用） */
	private String empName = "";
	/** 受診日 */
	private String checkupDate = "";
	/** 身長 */
	private String height = "";
	/** 体重 */
	private String weight = "";
	/** 収縮期血圧 */
	private String bpHigh = "";
	/** 拡張期血圧 */
	private String bpLow = "";
	/** HbA1c */
	private String hba1c = "";
	/** LDL コレステロール */
	private String ldl = "";
	/** 年度 */
	private String fiscalYear = "";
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

	public String getCheckupDate() {
		return checkupDate;
	}

	public void setCheckupDate(String checkupDate) {
		this.checkupDate = checkupDate;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getBpHigh() {
		return bpHigh;
	}

	public void setBpHigh(String bpHigh) {
		this.bpHigh = bpHigh;
	}

	public String getBpLow() {
		return bpLow;
	}

	public void setBpLow(String bpLow) {
		this.bpLow = bpLow;
	}

	public String getHba1c() {
		return hba1c;
	}

	public void setHba1c(String hba1c) {
		this.hba1c = hba1c;
	}

	public String getLdl() {
		return ldl;
	}

	public void setLdl(String ldl) {
		this.ldl = ldl;
	}

	public String getFiscalYear() {
		return fiscalYear;
	}

	public void setFiscalYear(String fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}
}
