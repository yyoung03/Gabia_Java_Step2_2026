package chapter10.Interface;

public class SmartTelevision_03 {

	public static void main(String[] args) {
		SmartTelevision smart = new SmartTelevision();
		
		smart.turnOn();
		smart.turnOff();
		smart.search("www.naver.com");
		smart.setVolume(20);
		smart.setVolume(5);
		System.out.println();
		
		//Remote 클래스에 정의되어 있는 메서드만 오버라이딩된 메소드 대입
		Remote rc = smart;
		rc.turnOn();
		rc.setVolume(-7);
		//rc.search();
		System.out.println();
		
		Searchable sc = smart;
		sc.search("www.daum.net");
		
	}

}
