package chapter18.lamdba;

@FunctionalInterface
interface Myfunction {

	public int square(int x);

}

public class Quiz {

	public static void main(String[] args) {
		
		Myfunction f = (x) -> x*x;
		System.out.println("12의 제곱근: "+f.square(12));

	}

}
