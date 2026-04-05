package com.kh.view;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SkewerView {
	
	private Scanner sc = new Scanner(System.in);
	
	private SkewerController skc = new SkewerController();

	
	public void mainMenu() {
		
		while(true) {
			System.out.println();
			System.out.println("꼬치구이 관리 프로그램입니다");
			System.out.println("1. 꼬치구이 조회하기");
			System.out.println("2. 꼬치구이 추가하기");
			System.out.println("3. 꼬치구이 수정하기");
			System.out.println("4. 꼬치구이 삭제하기");
			System.out.println("0. 프로그램 종료하기");
			System.out.println();
			System.out.print("어떤 기능을 이용하시겠습니까 > ");
			
			int menu = 0;
			try {
				menu = sc.nextInt();
				sc.nextLine();
			} catch(InputMismatchException e) {
				System.out.println("숫자를 입력해주세요");
				sc.nextLine();
				continue;
			}
			
			switch(menu) {
			case 1 : selectAll(); break;
			case 2 : addSkewer(); break;
			case 3 : updateSkewer(); break;
			case 4 : deleteSkewer(); break;
			case 0 : System.out.println("프로그램을 종료합니다"); sc.close(); return;
			default : System.out.println("다시 선택해주세요");
			}
			
			private selectAll() {
				
				List<Skewer> list = skc.selectAll();
				
			}
			
			
			
		}
	}
	
}
