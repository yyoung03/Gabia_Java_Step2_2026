package chapter18.lamdba;

interface MyFunctionInterFace {
	void showMsg(String message);
}


public class LambdaMain_03 {

	public static void main(String[] args) {
		MyFunctionInterFace f = s -> System.out.println(s);
		
		// #1
		f.showMsg("라다식 생성");
		
		//#2
		showMyMsg(f);
		
	}//main
	public static void showMyMsg(MyFunctionInterFace s) {
		s.showMsg("매개변수로 사용되는 람다식");
	}
}
