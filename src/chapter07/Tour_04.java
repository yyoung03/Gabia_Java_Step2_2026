package chapter07;

import java.util.Scanner;

public class Tour_04 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.print("관광객 수: ");
		int n = scan.nextInt(); //5
		// 초기화를 통해서 참조 메모리 확보(Guide의 객체 갯수)
		//guide.guest[0] ~ guide.guest[4]
		Guide guide = new Guide(n);
		
		System.out.println();
		System.out.println("관광객 등록");
		//이름 성별
		for(int i = 0; i < n; i++) {
//			String name = scan.next();
//			guide.guest[i].setName(name);
			System.out.print("이름: ");
			guide.guest[i].setName(scan.next());
			System.out.print("성별: ");
			guide.guest[i].setGender(scan.next());
		}
		System.out.println();

		outer: while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");
			
			int select = scan.nextInt();
			
			switch (select) {
			case 1:
				for (int i = 0; i < n; i++) {
					System.out.println("이름: " + guide.guest[i].getName() 
							+ " | 성별: " + guide.guest[i].getGender());
				}
				System.out.println("목적지: "+Guide.getPoint()+"\n");
				break;
			case 2: 
				System.out.println("변경할 목적지를 입력하시요: ");
				Guide.point = scan.next();
				System.out.println(Guide.point+"로 목적지가 변경되었습니다.");
				System.out.println("--------------------------");
				break;
			case 3: 
				System.out.println("종료 되었습니다.");
				break outer;
			}//switch
			
		}//while
		
		
	}

}
