package algorithms;

public class BubbleSort {
	public static void main(String[] args) {
		BubbleSort bSort = new BubbleSort();
		System.out.println("Hello");
		int[] sortedArr = bSort.sort(new int[] { 0, 8, 3, 3, 5, 4, 8 });
		for (int i : sortedArr) {
			System.out.println(i);
		}
//		System.out.println(sortedArr);
	}

	static public void bubbleSortOpt(int[] a) {
		boolean swapped = false;
		int j = 0;
		do {

			swapped = false;
			for (int i = 0; i < a.length - 1 - j; i++) {
				if (a[i] > a[i + 1]) {
					swap(a, i, i + 1);
					swapped = true;
				}
			}
			j++;
		} while (swapped);

	}

	// 1 3 4
	public static int[] swap(int[] arr, int x, int y) {
		int i = arr[y];

		arr[y] = arr[x];
		arr[x] = i;
		return arr;
	}

	public int[] sort(int[] arr) {
		boolean swapped = false;

		do {
			swapped = false;
			for (int i = 0; i < arr.length - 1; i++) {
				int x = i, y = i + 1;
				if (arr[x] > arr[y]) {
					swapped = true;
					arr = swap(arr, x, y);
				}
			}
		} while (swapped);

		return arr;
	}
}
