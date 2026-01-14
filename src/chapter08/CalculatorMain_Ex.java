package chapter08;

import java.util.Scanner;

public class CalculatorMain_Ex {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		Example[] calculators = { new CalPlus(), new CalMinus() };
		//Example calculators1 = new CalPlus();
		//Example calculators2 = new CalMinus();

		System.out.print("정수 A를 입력하세요: ");
		int a = scan.nextInt();
		System.out.print("정수 B를 입력하세요: ");
		int b = scan.nextInt();

//		CalPlus plus = new CalPlus();
//		plus.getResult(a, b);
//
//		CalMinus minus = new CalMinus();
//		minus.getResult(a, b);
		
		// 방법1.
		for(Example ca : calculators) { // for(int i=0; i < calculators.length; i++)
			System.out.println(ca.getClass().getSimpleName()+": "+ca.getResult(a, b));
		}
		System.out.println();
		
		// 방법2. 메서드 활용
		int plus = calc(new CalPlus(), a, b);
		System.out.println("두 수의 합: "+plus);
		int minus = calc(new CalMinus(), a, b);
		System.out.println("두 수의 차: "+minus);
		System.out.println();
		
		// 방법2. 메서드 활용
//		System.out.println("두 수의 합: "+calc(new CalPlus(), a, b));
//		System.out.println("두 수의 차: "+calc(new CalMinus(), a, b));
		
	}//main
	
	public static int calc(Example c1, int a, int b) {
		return c1.getResult(a, b);
		
	}

}//class
