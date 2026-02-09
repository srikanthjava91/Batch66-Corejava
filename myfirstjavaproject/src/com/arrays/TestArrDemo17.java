package com.arrays;

public class TestArrDemo17 {

	public static boolean visit(int[] visited, int val) {
		for (int i = 0; i < visited.length; i++) {
			if (visited[i] == val) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 1, 2, 3, 0, 0 };
		int[] visited = new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			int count = 1;
			if (!visit(visited, arr[i])) {
				for (int j = i + 1; j < arr.length; j++) {

					visited[i] = arr[i];
					if (arr[i] == arr[j]) {
						count++;
					}
				}
			}
			if (count > 1) {
				System.out.println(arr[i] + " count is " + count);
			}
		}

	}

}
