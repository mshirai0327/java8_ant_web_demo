package jp.example.kenko.service;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.common.BusinessException;
import jp.example.kenko.dao.EmployeeDao;
import jp.example.kenko.dto.EmployeeDto;
import jp.example.kenko.dto.EmployeeForm;
import jp.example.kenko.util.DateUtil;
import jp.example.kenko.util.DbUtil;

/**
 * 従業員の処理。
 */
public class EmployeeService {

	private static final int NAME_MAX = 50;

	public List<EmployeeDto> search(String keyword, String deptCd, boolean includeRetired) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new EmployeeDao(con).search(keyword, deptCd, includeRetired);
		} finally {
			DbUtil.close(con);
		}
	}

	/** @return 従業員。いなければ null */
	public EmployeeDto find(String empNo) throws SQLException {
		Connection con = null;
		try {
			con = DbUtil.getConnection();
			return new EmployeeDao(con).findByEmpNo(empNo);
		} finally {
			DbUtil.close(con);
		}
	}

	/** 入力チェック。@return エラーメッセージの一覧。問題がなければ空 */
	public List<String> validate(EmployeeForm form) throws SQLException {
		CodeService codeService = new CodeService();
		List<String> errors = new ArrayList<String>();

		if (!form.getEmpNo().matches("[0-9]{6}")) {
			errors.add("従業員番号は6桁の数字で入力してください");
		} else if (form.isNew() && find(form.getEmpNo()) != null) {
			errors.add("この従業員番号はすでに使われています");
		}
		if (form.getEmpName().isEmpty()) {
			errors.add("氏名を入力してください");
		} else if (form.getEmpName().length() > NAME_MAX) {
			errors.add("氏名は" + NAME_MAX + "文字以内で入力してください");
		}
		if (!form.getEmpKana().matches("[ァ-ヶー 　]+")) {
			errors.add("氏名カナは全角カタカナで入力してください");
		} else if (form.getEmpKana().length() > NAME_MAX) {
			errors.add("氏名カナは" + NAME_MAX + "文字以内で入力してください");
		}
		if (!CodeService.contains(codeService.getCodes(AppConst.CODE_GENDER), form.getGenderKbn())) {
			errors.add("性別を選択してください");
		}
		if (!CodeService.contains(codeService.getDepartments(), form.getDeptCd())) {
			errors.add("部署を選択してください");
		}

		Date birthDate = DateUtil.parse(form.getBirthDate());
		Date hireDate = DateUtil.parse(form.getHireDate());
		Date retireDate = DateUtil.parse(form.getRetireDate());
		if (birthDate == null) {
			errors.add("生年月日を正しく入力してください");
		}
		if (hireDate == null) {
			errors.add("入社日を正しく入力してください");
		}
		if (birthDate != null && hireDate != null && !birthDate.before(hireDate)) {
			errors.add("入社日は生年月日より後の日付にしてください");
		}
		if (!form.getRetireDate().isEmpty() && retireDate == null) {
			errors.add("退職日を正しく入力してください");
		}
		if (hireDate != null && retireDate != null && retireDate.before(hireDate)) {
			errors.add("退職日は入社日以降の日付にしてください");
		}
		return errors;
	}

	/** 新規登録または更新。form は validate 済みであること */
	public void save(EmployeeForm form, String userId) throws SQLException, BusinessException {
		EmployeeDto emp = new EmployeeDto();
		emp.setEmpNo(form.getEmpNo());
		emp.setEmpName(form.getEmpName());
		emp.setEmpKana(form.getEmpKana());
		emp.setGenderKbn(form.getGenderKbn());
		emp.setBirthDate(DateUtil.parse(form.getBirthDate()));
		emp.setDeptCd(form.getDeptCd());
		emp.setHireDate(DateUtil.parse(form.getHireDate()));
		emp.setRetireDate(DateUtil.parse(form.getRetireDate()));

		Connection con = null;
		try {
			con = DbUtil.getConnection();
			EmployeeDao dao = new EmployeeDao(con);
			if (form.isNew()) {
				if (dao.findByEmpNo(emp.getEmpNo()) != null) {
					throw new BusinessException("この従業員番号はすでに使われています");
				}
				dao.insert(emp, userId);
			} else {
				emp.setVersion(Integer.parseInt(form.getVersion()));
				if (dao.update(emp, userId) == 0) {
					throw new BusinessException("ほかの人が先に更新しました。一覧からやり直してください");
				}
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
