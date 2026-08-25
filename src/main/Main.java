package main;

import java.util.Scanner;

import constant.MenuConst;

public class Main {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		boolean running = true;

		while (running) {
			System.out.println(MenuConst.TITLE);
			System.out.print(MenuConst.MENU);
			String choice = scanner.nextLine();

			if (choice.equals(MenuConst.EXIT)) {
				running = false;
				System.out.println("終了します。");
			} else {
				System.out.println("選択されたのは: " + choice + "（まだ機能は未実装です）");
			}
			System.out.println();
		}
		scanner.close();
	}
}