package chapter08;

public class Manager extends Employee {

	String departkment;

	// 생성자
	public Manager(String name, int salary, String departkment) {
		super(name, salary);
		this.departkment = departkment;
	}

	@Override
	public void work() {
		System.out.println(name + " 팀장이 " + departkment + " 부서를 관리하고 있습니다.");

	}

	public void approveLeave(String employeeName) {
		System.out.println(name + " 팀장이 " + employeeName + "부서의 휴가를 승인했습니다.");
	}

}
