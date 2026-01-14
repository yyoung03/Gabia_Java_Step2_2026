package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class UserInfoMain_05 {

	public static void main(String[] args) {
		//userInfo타입의 ArrayList -> arr
		ArrayList<UserInfo> arr = new ArrayList<UserInfo>();

		Scanner scan = new Scanner(System.in);
		
	
		String str = "exit";
		
		while(true) {			
			UserInfo user = new UserInfo();
			System.out.println("아이디 생성(exit 입력시 종료): ");
			String pass = scan.next();
//			user.setId(scan.next());
//			if(user.getId().equals("exit")) {
//			if(pass.equals("exit")) {
			if(str.equals(pass)) {
				System.out.println("프로그램을 종료합니다.");
				return;
			}else {
				user.setId(pass);
				System.out.println("패스워드 입력: ");
				user.setPwd(scan.nextInt());
				
				arr.add(user);
			
				Iterator<UserInfo> it = arr.iterator();
				user = it.next();
				System.out.println(user.getId());
				System.out.println(user.getPwd());
			}
			
			
			
		}
		
	}

}
