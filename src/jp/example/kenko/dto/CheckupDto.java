package jp.example.kenko.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;

/**
 * 健康診断の結果。
 */
public class CheckupDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 健診ID */
	private int checkupId;
	/** 従業員番号 */
	private String empNo;
	/** 年度 */
	private int fiscalYear;
	/** 受診日 */
	private Date checkupDate;
	/** 身長 */
	private BigDecimal height;
	/** 体重 */
	private BigDecimal weight;
	/** 収縮期血圧 */
	private int bpHigh;
	/** 拡張期血圧 */
	private int bpLow;
	/** HbA1c */
	private BigDecimal hba1c;
	/** LDL コレステロール */
	private int ldl;
	/** 判定区分 */
	private String judgeKbn;
	/** 更新回数 */
	private int version;

	public int getCheckupId() {
		return checkupId;
	}

	public void setCheckupId(int checkupId) {
		this.checkupId = checkupId;
	}

	public String getEmpNo() {
		return empNo;
	}

	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}

	public int getFiscalYear() {
		return fiscalYear;
	}

	public void setFiscalYear(int fiscalYear) {
		this.fiscalYear = fiscalYear;
	}

	public Date getCheckupDate() {
		return checkupDate;
	}

	public void setCheckupDate(Date checkupDate) {
		this.checkupDate = checkupDate;
	}

	public BigDecimal getHeight() {
		return height;
	}

	public void setHeight(BigDecimal height) {
		this.height = height;
	}

	public BigDecimal getWeight() {
		return weight;
	}

	public void setWeight(BigDecimal weight) {
		this.weight = weight;
	}

	public int getBpHigh() {
		return bpHigh;
	}

	public void setBpHigh(int bpHigh) {
		this.bpHigh = bpHigh;
	}

	public int getBpLow() {
		return bpLow;
	}

	public void setBpLow(int bpLow) {
		this.bpLow = bpLow;
	}

	public BigDecimal getHba1c() {
		return hba1c;
	}

	public void setHba1c(BigDecimal hba1c) {
		this.hba1c = hba1c;
	}

	public int getLdl() {
		return ldl;
	}

	public void setLdl(int ldl) {
		this.ldl = ldl;
	}

	public String getJudgeKbn() {
		return judgeKbn;
	}

	public void setJudgeKbn(String judgeKbn) {
		this.judgeKbn = judgeKbn;
	}

	public int getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	}
}
