package algorithms;

import java.util.Arrays;

public class ThreeWayMerge {
	public static void main(String[] args) {
		int[] arr = { 2, 4, 7, 1, 3, 5, 9, 6, 8, 0, 10 };

		System.out.println("Aufruf von 3WayMergeSort: \n");
		int count = merge3Way(arr, 0, arr.length - 1);
		System.out.println("Sortiertes Array: " + Arrays.toString(arr));
		System.out.println("Anzahl der Aufrufe: " + count);

	}

	private static int merge3Way(int[] arr, int begin, int end) {

		if (end - begin > 0) {
			int leftMiddle = begin + (end - begin) / 3;
			int rightMiddle = begin + 2 * (end - begin) / 3;

			int i = merge3Way(arr, begin, leftMiddle);
			int j = merge3Way(arr, leftMiddle + 1, rightMiddle);
			int k = merge3Way(arr, rightMiddle + 1, end);

			merge(arr, begin, leftMiddle, rightMiddle, end);
			return i + j + k + 1;
		} else

			return 1;

	}

	private static void merge(int[] arr, int begin, int leftMiddle, int rightMiddle, int end) {
		int[] tmp = new int[arr.length];
		for (int i = begin; i <= end; i++)
			tmp[i] = arr[i];

		int i = begin, j = leftMiddle + 1, k = rightMiddle + 1, out = begin;

		System.out.printf("begin= %d end= %d\n", begin, end);
		
		System.out.printf("left: %d, leftMid: %d, rightMid, rightMid: %d, right: %d\n", begin, leftMiddle, rightMiddle, end);
		System.out.printf("Zu mergender Teil: " + Arrays.toString(Arrays.copyOfRange(arr, begin, end + 1)) + "\n");
		while (i <= leftMiddle && j <= rightMiddle && k <= end) {
			if (tmp[i] <= tmp[j] && tmp[i] <= tmp[k])
				arr[out++] = tmp[i++];
			else if (tmp[j] <= tmp[i] && tmp[j] <= tmp[k])
				arr[out++] = tmp[j++];
			else
				arr[out++] = tmp[k++];
		}

		while (i <= leftMiddle && j <= rightMiddle)
			arr[out++] = (tmp[i] <= tmp[j]) ? tmp[i++] : tmp[j++];
		while (i <= leftMiddle && k <= end)
			arr[out++] = (tmp[i] <= tmp[k]) ? tmp[i++] : tmp[k++];
		while (j <= rightMiddle && k <= end)
			arr[out++] = (tmp[j] <= tmp[k]) ? tmp[j++] : tmp[k++];

		while (i <= leftMiddle)
			arr[out++] = tmp[i++];
		while (j <= rightMiddle)
			arr[out++] = tmp[j++];
		while (k <= end)
			arr[out++] = tmp[k++];

	}
}
