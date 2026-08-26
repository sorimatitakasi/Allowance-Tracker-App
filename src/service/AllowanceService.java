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

	/** IDで1件検索（Update/Deleteの内部で使用） */
	public Allowance findById(int id) {
		for (Allowance a : allowances) {
			if (a.getId() == id) {
				return a;
			}
		}
		return null; // 見つからなかった場合
	}

	/** Update: IDを指定して内容を更新する。成功したらtrue */
	public boolean updateAllowance(int id, YearMonth yearMonth, String childName, int amount, String memo) {
		Allowance allowance = findById(id);
		if (allowance == null) {
			return false;
		}
		allowance.setYearMonth(yearMonth);
		allowance.setChildName(childName);
		allowance.setAmount(amount);
		allowance.setMemo(memo);
		return true;
	}

	/** Delete: IDを指定して削除する。成功したらtrue */
	public boolean deleteAllowance(int id) {
		Allowance allowance = findById(id);
		if (allowance == null) {
			return false;
		}
		allowances.remove(allowance);
		return true;
	}
}