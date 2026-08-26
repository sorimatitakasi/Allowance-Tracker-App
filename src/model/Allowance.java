package model;

import java.time.YearMonth;

/**
 * お小遣い1件分のデータを保持するModelクラス。
 * データ保持に専念し、業務処理は service.AllowanceService へ分ける。
 */
public class Allowance {
	private int id;
	private YearMonth yearMonth; // 例: 2026-08
	private String childName; // 誰に渡したか
	private int amount; // 金額
	private String memo; // メモ（任意）

	public Allowance(int id, YearMonth yearMonth, String childName, int amount, String memo) {
		this.id = id;
		this.yearMonth = yearMonth;
		this.childName = childName;
		this.amount = amount;
		this.memo = memo;
	}

	public int getId() {
		return id;
	}

	public YearMonth getYearMonth() {
		return yearMonth;
	}

	public void setYearMonth(YearMonth yearMonth) {
		this.yearMonth = yearMonth;
	}

	public String getChildName() {
		return childName;
	}

	public void setChildName(String childName) {
		this.childName = childName;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public String getMemo() {
		return memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
	}

	@Override
	public String toString() {
		return String.format("ID:%d | %s | %s | %,d円 | %s",
				id, yearMonth, childName, amount, memo);
	}
}