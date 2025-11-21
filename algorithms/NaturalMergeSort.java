package algorithms;

public class NaturalMergeSort {
	public static void main(String[] args) {
		int arr[] = { 2, 4, 7, 1, 3, 5, 9, 6, 8, 0, 10 };
		
		
		
		
		naturalMergeSort(arr, 0, arr.length);
	}

	private static void naturalMergeSort(int[] arr, int begin, int end) {
		boolean sorted = false;
		
		while(!sorted) {
			sorted = true;
			int left = begin;
			while(left < end) {			
				int mid = left;
				while(mid < end && arr[mid] <= arr[mid +1])
				{
					left++;
				}
				int right = mid+1;
				if(right == end) break;
				while(right < end && arr[right] <= arr[right+1]) {
					right++;
				}
				merge(arr, left, mid, right);
				sorted = false;
				left = right+1;
			}
		}
		
		
	}

	private static void merge(int[] arr, int begin, int mid, int end) {
		
	}
}
