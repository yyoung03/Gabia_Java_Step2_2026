package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class MemberHashMap {

	private HashMap<Integer, String> hashMap;

	// 생성자(HashMap 참조 메모리 확보)
	public MemberHashMap() {
		hashMap = new HashMap<Integer, String>();
	}

	// addMember
	public void addMember(Member member) {
		hashMap.put(member.memberId(), member.memberName());
	}

	// removeMember: hashMap.sontainsKey(memberId)
	public boolean removeMember(int memberId) {
		while (hashMap.containsKey(memberId)) {
			hashMap.remove(memberId);
			return true;
		} // while
		System.out.println(memberId + "가 존재하지 않습니다.");
		return false;
	}

	// =============
//	public void removeMember(int memberId) {
//		if(hashMap.containsKey(memberId)) {
//			hashMap.remove(memberId);
//			System.out.println("멤버삭제!");
//		}
//		else {
//			System.out.println("존재하지 않는멤버입니다");
//		}
//	}
	// =============

	public void showAllMember() {
//		for(Map.Entry<Integer, String> entry:hashMap.entrySet()) {
//			System.out.println(entry.getKey()+": "+entry.getValue());
//		}
		Iterator<Integer> ir = hashMap.keySet().iterator();

		while (ir.hasNext()) {
			int key = ir.next();
			String member = hashMap.get(key);
			System.out.println(member);
		}
	}
//	public void showAllMember() {
//		 for (Member m : hashMap.values()) {
//		        System.out.println(m);
//		    }	
//		 }

}
