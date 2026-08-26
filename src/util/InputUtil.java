package util;

import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * ユーザー入力の受け取りと簡単な入力チェックをまとめたユーティリティクラス。
 */
public class InputUtil {

	private final Scanner scanner;

	public InputUtil(Scanner scanner) {
		this.scanner = scanner;
	}

	/** 文字列をそのまま受け取る */
	public String readLine(String prompt) {
		System.out.print(prompt);
		return scanner.nextLine().trim();
	}

	/** 数値のみを受け取る。数値以外はエラー表示して再入力させる */
	public int readInt(String prompt) {
		while (true) {
			System.out.print(prompt);
			String line = scanner.nextLine().trim();
			try {
				return Integer.parseInt(line);
			} catch (NumberFormatException e) {
				System.out.println("※ 数値を入力してください。");
			}
		}
	}

	/** "yyyy-MM" 形式の年月を受け取る。形式が違えばエラー表示して再入力させる */
	public YearMonth readYearMonth(String prompt) {
		while (true) {
			System.out.print(prompt);
			String line = scanner.nextLine().trim();
			try {
				return YearMonth.parse(line);
			} catch (DateTimeParseException e) {
				System.out.println("※ 年月は yyyy-MM の形式で入力してください（例: 2026-08）。");
			}
		}
	}
}