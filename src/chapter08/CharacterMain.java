package chapter08;

import java.util.Scanner;

public class CharacterMain {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		Character[] character = {new Warrior(), new Mage()};
		
		System.out.print("공격력을 입력하시오: ");
		int a = scan.nextInt();
		
		for(Character ch : character) {
			System.out.println(ch.getClass().getSimpleName()+"의 공격력은 "+ ch.attack(a)+"이다.");
		}

	}

}
