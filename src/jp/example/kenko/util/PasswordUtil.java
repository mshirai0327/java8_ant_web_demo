package jp.example.kenko.util;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * パスワードのハッシュ化。
 * 保存形式は「繰り返し回数:ソルト:ハッシュ」（ソルトとハッシュは Base64）。
 */
public final class PasswordUtil {

	private static final int ITERATIONS = 210000;
	private static final int KEY_BITS = 256;

	/** ユーザーがいないときに照合する値。応答時間でユーザーの有無が分からないようにする */
	public static final String DUMMY_HASH = hash("dummy");

	private PasswordUtil() {
	}

	public static String hash(String password) {
		byte[] salt = new byte[16];
		new SecureRandom().nextBytes(salt);
		Base64.Encoder encoder = Base64.getEncoder();
		return ITERATIONS + ":" + encoder.encodeToString(salt) + ":"
				+ encoder.encodeToString(derive(password, salt, ITERATIONS));
	}

	public static boolean matches(String password, String stored) {
		String[] parts = stored.split(":");
		byte[] salt = Base64.getDecoder().decode(parts[1]);
		byte[] expected = Base64.getDecoder().decode(parts[2]);
		return MessageDigest.isEqual(expected, derive(password, salt, Integer.parseInt(parts[0])));
	}

	private static byte[] derive(String password, byte[] salt, int iterations) {
		try {
			PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, iterations, KEY_BITS);
			return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
		} catch (GeneralSecurityException e) {
			throw new IllegalStateException(e);
		}
	}

	/** ユーザーを足すときに使う。Eclipse で引数にパスワードを指定して実行すると、ハッシュを表示する */
	public static void main(String[] args) {
		System.out.println(hash(args[0]));
	}
}
