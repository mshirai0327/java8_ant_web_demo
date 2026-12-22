package jp.example.kenko.service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.example.kenko.common.BusinessException;
import jp.example.kenko.dao.CheckupDao;
import jp.example.kenko.dto.CheckupDto;
import jp.example.kenko.dto.CheckupForm;
import jp.example.kenko.dto.CheckupListDto;
import jp.example.kenko.util.DateUtil;
import jp.example.kenko.util.DbUtil;

/**
 * 健康診断の処理。
 */
public class CheckupService {

	public List<CheckupListDto> search(int fiscalYear, String deptCd, String judgeKbn) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new CheckupDao(con).search(fiscalYear, deptCd, judgeKbn);
		} finally {
			DbUtil.close(con);
		}
	}

	/** @return 健診結果。なければ null */
	public CheckupDto find(String empNo, int fiscalYear) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new CheckupDao(con).find(empNo, fiscalYear);
		} finally {
			DbUtil.close(con);
		}
	}

	/** 入力チェック。@return エラーメッセージの一覧。問題がなければ空 */
	public List<String> validate(CheckupForm form) {
		List<String> errors = new ArrayList<String>();
		Date date = DateUtil.parse(form.getCheckupDate());
		if (date == null) {
			errors.add("受診日を正しく入力してください");
		} else if (date.after(new java.util.Date())) {
			errors.add("受診日に未来の日付は入力できません");
		} else if (DateUtil.getFiscalYear(date) != Integer.parseInt(form.getFiscalYear())) {
			errors.add("受診日は" + form.getFiscalYear() + "年度の日付にしてください");
		}
		checkDecimal(errors, "身長", form.getHeight(), "100.0", "250.0");
		checkDecimal(errors, "体重", form.getWeight(), "20.0", "300.0");
		checkInt(errors, "血圧（上）", form.getBpHigh(), 50, 300);
		checkInt(errors, "血圧（下）", form.getBpLow(), 30, 200);
		checkDecimal(errors, "HbA1c", form.getHba1c(), "3.0", "20.0");
		checkInt(errors, "LDL コレステロール", form.getLdl(), 10, 500);
		if (errors.isEmpty() && Integer.parseInt(form.getBpHigh()) <= Integer.parseInt(form.getBpLow())) {
			errors.add("血圧は、上が下より大きくなるように入力してください");
		}
		return errors;
	}

	private void checkInt(List<String> errors, String label, String value, int min, int max) {
		if (!value.matches("[0-9]{1,3}") || Integer.parseInt(value) < min || Integer.parseInt(value) > max) {
			errors.add(label + "は" + min + "〜" + max + "の整数で入力してください");
		}
	}

	private void checkDecimal(List<String> errors, String label, String value, String min, String max) {
		if (!value.matches("[0-9]{1,3}(\\.[0-9])?") || new BigDecimal(value).compareTo(new BigDecimal(min)) < 0
				|| new BigDecimal(value).compareTo(new BigDecimal(max)) > 0) {
			errors.add(label + "は" + min + "〜" + max + "の数値（小数1桁まで）で入力してください");
		}
	}

	/** 入力内容を DTO に変え、判定も付ける。form は validate 済みであること */
	public CheckupDto toDto(CheckupForm form) {
		CheckupDto dto = new CheckupDto();
		dto.setEmpNo(form.getEmpNo());
		dto.setFiscalYear(Integer.parseInt(form.getFiscalYear()));
		dto.setCheckupDate(DateUtil.parse(form.getCheckupDate()));
		dto.setHeight(new BigDecimal(form.getHeight()));
		dto.setWeight(new BigDecimal(form.getWeight()));
		dto.setBpHigh(Integer.parseInt(form.getBpHigh()));
		dto.setBpLow(Integer.parseInt(form.getBpLow()));
		dto.setHba1c(new BigDecimal(form.getHba1c()));
		dto.setLdl(Integer.parseInt(form.getLdl()));
		dto.setJudgeKbn(new JudgeLogic().judge(dto));
		if (!form.isNew()) {
			dto.setVersion(Integer.parseInt(form.getVersion()));
		}
		return dto;
	}

	/** 新規登録または更新。form は validate 済みであること */
	public void save(CheckupForm form, String userId) throws SQLException, BusinessException {
		CheckupDto dto = toDto(form);
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			CheckupDao dao = new CheckupDao(con);
			if (form.isNew()) {
				if (dao.find(dto.getEmpNo(), dto.getFiscalYear()) != null) {
					throw new BusinessException("ほかの人が先に登録しました。一覧からやり直してください");
				}
				dao.insert(dto, userId);
			} else if (dao.update(dto, userId) == 0) {
				throw new BusinessException("ほかの人が先に更新しました。一覧からやり直してください");
			}
			con.commit();
		} catch (SQLException e) {
			DbUtil.rollback(con);
			throw e;
		} finally {
			DbUtil.close(con);
		}
	}
}
