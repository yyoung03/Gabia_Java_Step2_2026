package chapter10.Multilnterface;

import java.util.Scanner;

public class SchedulerMain_01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		out:while (true) {
			System.out.println();
			System.out.println("R or r : 한명씩 차례로 할당");
			System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
			System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
			System.out.println("S or s : 종료");
			System.out.print("전화 상담 방식을 선택하세요 : ");
			
			// toUpperCase(): 대소문자 구분하지 않음
			char input = scan.next().toUpperCase().charAt(0);
			int ch = (int)input; //문자/숫자 둘다 인식 가능
			
//			Scheduler R = new RoundRobin();
			RoundRobin R = new RoundRobin();
			LeastJob L = new LeastJob();
			PriorityAllocation P = new PriorityAllocation();
			
//			System.out.println(ch);
			// R/82 L/76 P/80 S/83
			
			switch (ch) {
			case 'R': 
				R.getNextCall();
				R.sendCallToAgent();
				break;
			case 76:
				L.getNextCall();
				L.sendCallToAgent();
				break;
			case 80:
//				P.getNextCall();
//				P.sendCallToAgent();
				runScheduler(new PriorityAllocation());
				break;
			case 83:
				System.out.println("종료되었습니다.");
				return;
			default:
			System.out.println("잘못된 입력입니다.");
			}
			//===========================
		}
	}
	public static void runScheduler(Scheduler scheduler) {
		scheduler.getNextCall();
		scheduler.sendCallToAgent();
	}

}
