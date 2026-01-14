package chapter08;

public class StudentMain_04 {

	public static void main(String[] args) {
		
		Student stu = new Student("홍길동", "010-4665-2412", 22101);
		
		System.out.println("이름: "+stu.name);
		System.out.println("전화번호: "+stu.phone);
		System.out.println("학번: "+stu.studentNo);
	}

}
