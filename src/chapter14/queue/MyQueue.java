package chapter14.queue;

import java.util.ArrayList;

class MyQueue{
	
	ArrayList<String> arrayQu = new ArrayList<String>();
	
	public void enQueue(String data) {
		arrayQu.add(data); //추가
	}
	
	public String deQueue() {
		int len = arrayQu.size();
		
		if(len == 0) {
			System.out.println("큐가 비어 있습니다.");
			return null;
		}
		return (arrayQu.remove(0));

	}

	@Override
	public String toString() {
		return arrayQu.toString();
	}
	
	
	
}
