package jp.example.kenko.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import jp.example.kenko.common.AppConst;
import jp.example.kenko.dto.CheckupDto;

/**
 * 健診結果の判定。項目ごとに A〜D を付け、いちばん悪いものを全体の判定にする。
 *
 * 基準値は練習用に簡単にしたもの。実際の健康の判断には使えない。
 */
public class JudgeLogic {

	private static final BigDecimal BMI_LOW = new BigDecimal("18.5");
	private static final BigDecimal BMI_HIGH = new BigDecimal("25.0");

	public String judge(CheckupDto dto) {
		String result = judgeBmi(calcBmi(dto.getHeight(), dto.getWeight()));
		result = worse(result, judgeHigh(dto.getBpHigh(), 130, 140, 160));
		result = worse(result, judgeHigh(dto.getBpLow(), 85, 90, 100));
		// HbA1c は小数1桁なので、10倍して整数で比べる
		result = worse(result, judgeHigh(dto.getHba1c().movePointRight(1).intValue(), 56, 60, 65));
		result = worse(result, judgeHigh(dto.getLdl(), 120, 140, 180));
		return result;
	}

	/** BMI = 体重(kg) ÷ 身長(m) ÷ 身長(m)。小数1桁に四捨五入 */
	public BigDecimal calcBmi(BigDecimal heightCm, BigDecimal weightKg) {
		BigDecimal heightM = heightCm.movePointLeft(2);
		return weightKg.divide(heightM.multiply(heightM), 1, RoundingMode.HALF_UP);
	}

	private String judgeBmi(BigDecimal bmi) {
		if (bmi.compareTo(BMI_LOW) < 0 || bmi.compareTo(BMI_HIGH) >= 0) {
			return AppConst.JUDGE_C;
		}
		return AppConst.JUDGE_A;
	}

	/** 値が高いほど悪い項目の判定。b、c、d はそれぞれの判定になる最小の値 */
	private String judgeHigh(int value, int b, int c, int d) {
		if (value >= d) {
			return AppConst.JUDGE_D;
		}
		if (value >= c) {
			return AppConst.JUDGE_C;
		}
		if (value >= b) {
			return AppConst.JUDGE_B;
		}
		return AppConst.JUDGE_A;
	}

	/** 判定区分は A < B < C < D の順に悪い */
	private String worse(String a, String b) {
		return a.compareTo(b) >= 0 ? a : b;
	}
}
