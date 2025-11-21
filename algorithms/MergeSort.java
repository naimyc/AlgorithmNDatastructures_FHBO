package algorithms;

public class MergeSort {
	
	public static void main(String[] args) {
		/*
		 * Merge Sort = Recursively Divide Array in 2, sort, recombine
		 * run-time complexity = O(n log n)
		 * space complexity = O(n)
		 *
		 * */
		int[] array = {4,2,9, 5};
		mergeSort(array);
		
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
	}

	private static void mergeSort(int[] array) {

		int length = array.length;
		if(length <= 1) return;
		
		int middle = length /2;
		int[] leftArr = new int[middle];
		int[] rightArr = new int[length - middle];
		
		int j = 0;
		
		for(int i = 0; i < length ; i++) {
			if(i < middle)
				leftArr[i] = array[i]; 
			else
				rightArr[j++] = array[i];
		}
		
		mergeSort(leftArr);
		mergeSort(rightArr);
		
		merge(leftArr, rightArr, array);
		
	}

	private static void merge(int[] leftArr, int[] rightArr, int[] array) {
		
		int leftSize = array.length / 2;
		int rightSize = array.length - leftSize;
		
		int i = 0, l = 0, r = 0;
		
		while(l < leftSize && r < rightSize)
			if(leftArr[l] < rightArr[r])
				array[i++] = leftArr[l++];
			else 
				array[i++] = rightArr[r++];
		
		while(l < leftSize) 
			array[i++] = leftArr[l++];
		
		while(r < rightSize) 
			array[i++] = rightArr[r++];
		
		
	}

}
