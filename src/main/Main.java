package main;

import java.time.YearMonth;
import java.util.List;
import java.util.Scanner;

import constant.MenuConst;
import model.Allowance;
import service.AllowanceService;
import util.InputUtil;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		InputUtil inputUtil = new InputUtil(scanner);
		AllowanceService service = new AllowanceService();

		boolean running = true;
		while (running) {
			System.out.println(MenuConst.TITLE);
			System.out.print(MenuConst.MENU);
			String choice = scanner.nextLine();

			switch (choice) {
			case "1":
				create(inputUtil, service);
				break;
			case "2":
				read(service);
				break;
			case "3":
				update(inputUtil, service);
				break;
			case "4":
				delete(inputUtil, service);
				break;
			case "0":
				running = false;
				System.out.println("終了します。");
				break;
			default:
				System.out.println("選択されたのは: " + choice + "（まだ機能は未実装です）");
			}
			System.out.println();
		}
		scanner.close();
	}

	// ---- Create ----
	private static void create(InputUtil inputUtil, AllowanceService service) {
		YearMonth yearMonth = inputUtil.readYearMonth("年月（例: 2026-08）：");
		String childName = inputUtil.readLine("子供の名前：");
		int amount = inputUtil.readInt("金額：");
		String memo = inputUtil.readLine("メモ（なければ空でEnter）：");

		Allowance allowance = service.addAllowance(yearMonth, childName, amount, memo);
		System.out.println("登録しました -> " + allowance);
	}

	// ---- Read ----
	private static void read(AllowanceService service) {
		List<Allowance> allowances = service.showAllowances();
		if (allowances.isEmpty()) {
			System.out.println("まだ記録がありません。");
			return;
		}
		System.out.println("--- 一覧 ---");
		for (Allowance a : allowances) {
			System.out.println(a);
		}
	}

	// ---- Update ----
	private static void update(InputUtil inputUtil, AllowanceService service) {
		int id = inputUtil.readInt("更新したいID：");
		Allowance existing = service.findById(id);
		if (existing == null) {
			System.out.println("※ そのIDのデータは見つかりませんでした。");
			return;
		}
		System.out.println("現在の内容: " + existing);

		YearMonth yearMonth = inputUtil.readYearMonth("新しい年月（例: 2026-08）：");
		String childName = inputUtil.readLine("新しい子供の名前：");
		int amount = inputUtil.readInt("新しい金額：");
		String memo = inputUtil.readLine("新しいメモ：");

		boolean success = service.updateAllowance(id, yearMonth, childName, amount, memo);
		System.out.println(success ? "更新しました。" : "更新に失敗しました。");
	}

	// ---- Delete ----
	private static void delete(InputUtil inputUtil, AllowanceService service) {
		int id = inputUtil.readInt("削除したいID：");
		boolean success = service.deleteAllowance(id);
		System.out.println(success ? "削除しました。" : "※ そのIDのデータは見つかりませんでした。");
	}
}