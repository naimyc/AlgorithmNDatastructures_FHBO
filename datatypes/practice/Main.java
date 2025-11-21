package datatypes.practice;

import java.util.Random;

public class Main {
	
	public static void main(String[] args) {
		
		StackNode<Integer> stack = new StackNode<Integer>();
		

		for (int i = 0; i < 10; i++) {
			stack.push((int) new Random().nextInt(1, 100));
		}
		
		for (int i = 0; i < 10; i++) {
			System.out.printf("POS %d, VAL %d\n", i, stack.pop());
		}
		
	}

}
