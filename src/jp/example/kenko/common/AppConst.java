package jp.example.kenko.common;

/**
 * 定数クラス。
 */
public final class AppConst {

	/** セッションのキー: ログインユーザー */
	public static final String SESSION_USER = "loginUser";
	/** セッションのキー: 画面トークン（CSRF 対策） */
	public static final String SESSION_TOKEN = "token";
	/** セッションのキー: 次の画面で1回だけ表示するメッセージ */
	public static final String SESSION_MESSAGE = "message";
	/** セッションのキー: 従業員の入力内容 */
	public static final String SESSION_EMPLOYEE_FORM = "employeeForm";
	/** セッションのキー: 健診結果の入力内容 */
	public static final String SESSION_CHECKUP_FORM = "checkupForm";

	/** 権限区分: 健康管理担当 */
	public static final String ROLE_STAFF = "1";
	/** 権限区分: 産業医 */
	public static final String ROLE_DOCTOR = "2";

	/** 判定区分 */
	public static final String JUDGE_A = "A";
	public static final String JUDGE_B = "B";
	public static final String JUDGE_C = "C";
	public static final String JUDGE_D = "D";
	/** 検索条件でだけ使う「未受診」。DB には入らない */
	public static final String JUDGE_NONE = "-";

	/** コード種別 */
	public static final String CODE_GENDER = "GENDER";
	public static final String CODE_JUDGE = "JUDGE";
	public static final String CODE_REASON = "REASON";
	public static final String CODE_WORK = "WORK";

	private AppConst() {
	}
}
