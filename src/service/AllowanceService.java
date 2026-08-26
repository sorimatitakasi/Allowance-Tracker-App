package service;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

import model.Allowance;

/**
 * お小遣いレコードを管理するServiceクラス。
 * 今回はまず「登録（Create）」だけを実装する。
 */
public class AllowanceService {
	private final List<Allowance> allowances = new ArrayList<>();
	private int nextId = 1; // 登録するたびに採番する連番ID

	/** Create: 新しいレコードを登録する */
	public Allowance addAllowance(YearMonth yearMonth, String childName, int amount, String memo) {
		Allowance allowance = new Allowance(nextId, yearMonth, childName, amount, memo);
		allowances.add(allowance);
		nextId++;
		return allowance;
	}

	/** Read: 全件取得 */
	public List<Allowance> showAllowances() {
		return allowances;
	}
}