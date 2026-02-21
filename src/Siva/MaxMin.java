package Siva;

public class MaxMin {

	    static void minHeapify(int[] arr, int n, int i) {
	        int smallest = i;
	        int left = 2 * i + 1;
	        int right = 2 * i + 2;

	        if (left < n && arr[left] < arr[smallest])
	            smallest = left;

	        if (right < n && arr[right] < arr[smallest])
	            smallest = right;

	        if (smallest != i) {
	            int temp = arr[i];
	            arr[i] = arr[smallest];
	            arr[smallest] = temp;

	            minHeapify(arr, n, smallest);
	        }
	    }

	 
	    static void convertToMinHeap(int[] arr, int n) {
	        for (int i = (n / 2) - 1; i >= 0; i--) {
	            minHeapify(arr, n, i);
	        }
	    }

	    static void printHeap(int[] arr, int n) {
	        for (int i = 0; i < n; i++)
	            System.out.print(arr[i] + " ");
	        System.out.println();
	    }

	    public static void main(String[] args) {

	      
	        int[] arr = { 90, 15, 10, 7, 12, 2 };
	        int n = arr.length;

	        System.out.print("Max Heap: ");
	        printHeap(arr, n);

	        convertToMinHeap(arr, n);

	        System.out.print("Min Heap: ");
	        printHeap(arr, n);
	    }
	}


