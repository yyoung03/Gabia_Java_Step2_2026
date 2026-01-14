package chapter09;

public class HttpServletMain_03 {
	//method
	public static void method(HttpServlet http) {
		http.service();
	}
	
	public static void main(String[] args) {
		method(new LoginService());
		method(new FileDownloadService());
	}

}
