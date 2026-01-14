package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PersonManager {
	
	public void personMgr() {
		
		int select;
		Person p;
		
		//Person객체들만 저장할 ArraryList생성(personarr)
		ArrayList<Person> personarr = new ArrayList<Person>();
		
		while(true) {
			System.out.print("(1)회원가입, (2)정보삭제,(3)정보검색,(4)종료:");
			
			Scanner scan = new Scanner(System.in);
			select = scan.nextInt();
			
			switch (select) {
			case 1: {
				//personArr객체에 Person 클래스 객체의 정보를 추가
				p = new Person();
				System.out.print("이름: ");
				p.setName(scan.next());
				
				System.out.print("나이: ");
				p.setAge(scan.nextInt());
			
				System.out.println("전화번호: ");
				p.setTel(scan.next());
				
				personarr.add(p);
				System.out.println("회원가입 완료");
				break;
			}
			case 2: {
				System.out.println("탈되회원 이름");
				String name = scan.next();
				
				for(int i = 0; i < personarr.size(); i++) {
					if(personarr.get(i).getName().equals(name)) {
						personarr.remove(i);
						System.out.println(name+"님의 정보가 삭제되었습니다.");
						break;
					}else {
						if(i+1 == personarr.size())
						System.out.println(name+"님의 정보는 존재하지 않는 정보입니다.");
					}//if
				}//for
				break;
			}//case2
			case 3: {
				System.out.println("---정보를 출력합니다--");
				System.out.println("등록인원은 " + personarr.size() + "명");
				
				Iterator<Person> it = personarr.iterator();
				while (it.hasNext()) {
					p = it.next();
					System.out.println("이름: "+p.getName());
					System.out.println("나이: "+p.getAge());
					System.out.println("전화번호: "+p.getTel());
				}
				break;
			}
			default:
				System.out.println("종료되었습니다.");
				return;
			}
			
			
		}//while
		
		
		
	}//personMgr
	
}
