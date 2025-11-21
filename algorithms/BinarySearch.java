package algorithms;

public class BinarySearch {
	public static void main(String[] args) {
		
		int[] array = new int[100];
		
		for (int i = 0; i < array.length; i++) {
			array[i] = i;
		}
//		char[] cArr = {'A', 'B', 'C', 'D', 'E', 'F', 'G'};
		
		
		
		System.out.println("Value: "+ binarySearch(array, 36));
	}

	private static int binarySearch(int[] array, int target) {
		int low = 0, high = array.length - 1;
		
		while(low <= high) {
			int middle = low + (high - low) /2;
			int value = array[middle];
			
			if(value == target) return middle;
			else if(target < value) {
				high = middle -1;
			}else if (target > value) {
				low = middle +1;
			}
			System.out.println("Middle: " + value);
		}
		
		return -1;
		
		
	}
}
