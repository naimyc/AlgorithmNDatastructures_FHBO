package algorithms;

public class QuickSort {
	public static void main(String[] args) {
		int arr[] = {2, 5, 3, 1, 0, 13, 4};
		quickSort(arr, 0, arr.length-1);
		
		for (int i : arr) {
			System.out.print(i+ " ");
		}
	}

	private static void quickSort(int[] arr, int start, int end) {
		
		if(end <= start) return;
		int pivot = partition(arr, start, end);
		
		quickSort(arr, start, pivot -1);
		quickSort(arr, pivot +1, end);
	}

	private static int partition(int[] arr, int start, int end) {
		int pivot = arr[end], i = start -1;
		
		for (int j = start; j <= end -1; j++) {
			if(arr[j] < pivot) {
				i++;
				
				
				// Swap i & j so the smaller number moves to the left
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;				
			}
		}
		i++;
		int temp = arr[i];
		arr[i] = arr[end];
		arr[end] = temp;
		
		return i;
	}
}
