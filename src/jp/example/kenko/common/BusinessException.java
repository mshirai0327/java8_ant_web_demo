package jp.example.kenko.common;

/**
 * 業務エラー。メッセージをそのまま画面に表示してよいものに使う。
 * （DB の障害などのシステムエラーには使わない）
 */
public class BusinessException extends Exception {

	private static final long serialVersionUID = 1L;

	public BusinessException(String message) {
		super(message);
	}
}
