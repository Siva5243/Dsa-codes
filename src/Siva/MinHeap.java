package Siva;

public class MinHeap {
	
	    int[] heap;
	    int size;
	    int capacity;

	    MinHeap(int capacity) {
	        this.capacity = capacity;
	        heap = new int[capacity];
	        size = 0;
	    }

	    int parent(int i) {
	        return (i - 1) / 2;
	    }

	    int left(int i) {
	        return 2 * i + 1;
	    }

	    int right(int i) {
	        return 2 * i + 2;
	    }

	    void insert(int key) {
	        if (size == capacity) {
	            System.out.println("Heap Overflow");
	            return;
	        }

	        heap[size] = key;
	        int i = size;
	        size++;

	        while (i != 0 && heap[parent(i)] > heap[i]) {
	            int temp = heap[i];
	            heap[i] = heap[parent(i)];
	            heap[parent(i)] = temp;
	            i = parent(i);
	        }
	    }

	    void minHeapify(int i) {
	        int smallest = i;
	        int l = left(i);
	        int r = right(i);

	        if (l < size && heap[l] < heap[smallest])
	            smallest = l;

	        if (r < size && heap[r] < heap[smallest])
	            smallest = r;

	        if (smallest != i) {
	            int temp = heap[i];
	            heap[i] = heap[smallest];
	            heap[smallest] = temp;
	            minHeapify(smallest);
	        }
	    }

	    int deleteMin() {
	        if (size <= 0)
	            return -1;

	        if (size == 1) {
	            size--;
	            return heap[0];
	        }

	        int root = heap[0];
	        heap[0] = heap[size - 1];
	        size--;

	        minHeapify(0);

	        return root;
	    }

	    void display() {
	        for (int i = 0; i < size; i++)
	            System.out.print(heap[i] + " ");
	        System.out.println();
	    }

	    public static void main(String[] args) {

	        MinHeap h = new MinHeap(10);

	        h.insert(10);
	        h.insert(20);
	        h.insert(5);
	        h.insert(6);
	        h.insert(1);

	        System.out.print("Min Heap: ");
	        h.display();

	        System.out.println("Deleted Min: " + h.deleteMin());

	        System.out.print("After Deletion: ");
	        h.display();
	    }
	}

 
