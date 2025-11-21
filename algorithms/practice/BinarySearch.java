package algorithms.practice;

import java.util.Arrays;

public class BinarySearch {
	public static void main(String[] args) {
		int[] arr = {2, 4, 5,7,9};
		
		
		System.out.println("Index found at: "+ binarySearch(arr, 4));
	}

	private static int binarySearch(int[] arr, int target) {
		
		if(arr.length <= 0) return -1;
		
		int l = 0, h = arr.length;
		
		
		while(l<=h) {
			int middle = l + (h-l) / 2;

			if(arr[middle] == target) return middle;
			else if(arr[middle] < target) l = middle +1;
			else if(arr[middle] > target) h = middle -1;
		}
		return -1;
		
	}

}
