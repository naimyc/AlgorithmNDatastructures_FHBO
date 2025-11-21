package algorithms.practice;

import java.util.Arrays;

public class SelectionSort {
	public static void main(String[] args) {
int[] arr = {2,1, 4, 5,7, 3,9};
		
		selectionSort(arr);
		
		System.out.println("Arr: "+ Arrays.toString(arr));
	}

	private static void selectionSort(int[] arr) {
		for (int i = 0; i < arr.length-1; i++) {
			int min = i;
			for (int j = i+1; j < arr.length; j++) {
				if(arr[i] > arr[j])
					min = j;
			}
			swap(arr, i, min);
		}
	}

	private static void swap(int[] arr, int i, int min) {
		int tmp = arr[i];
		arr[i] = arr[min];
		arr[min] = tmp;
		
		
	}
}
