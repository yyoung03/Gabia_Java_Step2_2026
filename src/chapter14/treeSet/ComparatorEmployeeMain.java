package chapter14.treeSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparatorEmployeeMain {

	public static void main(String[] args) {
		List<Employee> emp = new ArrayList<Employee>();
		
		emp.add(new Employee("Alice", 30));
		emp.add(new Employee("Bob", 25));
		emp.add(new Employee("Charli", 35));
		
		Collections.sort(emp, new NameComparator());
		
		System.out.println("이름을 기준으로 오름차순 정렬");
		for(Employee employee : emp) {
			System.out.println(employee);
		}
		
		Collections.sort(emp, new AgeComparator());
		
		System.out.println("나이를 기준으로 오름차순 정렬");
		for(Employee employee : emp) {
			System.out.println(employee);
		}

		
		

	}

}
