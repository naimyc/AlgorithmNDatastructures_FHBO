package algorithms.practice;

import java.util.Arrays;

public class InsertionSort {
	public static void main(String[] args) {
		int[] arr = {2,1, 4, 5,7, 3,9};
		
		insertionSort(arr);
		
		System.out.println("Arr: "+ Arrays.toString(arr));
	}

	private static void insertionSort(int[] arr) {
		
		for (int i = 1; i < arr.length; i++) {
			int tmp = arr[i];
			int dIndx = i -1;
			while((dIndx >= 0) && arr[dIndx] > tmp) {
				arr[dIndx +1] = arr[dIndx];
				dIndx--;
			}
			arr[dIndx +1] = tmp;
			
		}
	}
}
