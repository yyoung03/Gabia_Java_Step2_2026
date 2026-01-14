package chapter08;

import java.util.Scanner;

public class Example_03 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		System.out.print("공격력을 입력하시오: ");
		int power = scan.nextInt();
		
		// 메서드 활용
		System.out.println("전사의 스킬: "+useSkill(new Warrior(), power));
		System.out.println("마법사의 스킬: "+useSkill(new Mage(), power));
	}
	//------------------------------
	//메서드(다형성 핵심)
	private static int useSkill(Character ch, int dmg) {
		return ch.attack(dmg);
	}//useSkill
}
