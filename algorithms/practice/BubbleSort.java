package algorithms.practice;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		int[] arr = {2,1, 4, 5,7, 3,9};
		
		bubbleSort(arr);
		
		System.out.println("Arr: "+ Arrays.toString(arr));
		
		
	}

	private static void bubbleSort(int[] arr) {
		boolean sorted = false;
		
		do {
			sorted = true;
			for (int i = 0; i < arr.length-1; i++) {
				if(arr[i] > arr[i+1])
				{
					swap(arr, i, i+1);
					sorted = false;
				}
			}
			
		}while(!sorted);
	}

	private static void swap(int[] arr, int i, int j) {
		int tmp = arr[i];
		
		arr[i] = arr[j];
		arr[j] = tmp;
	}
	
	
}
