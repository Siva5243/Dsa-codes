package Siva;

public class Flooding {
	
	    static int foldingHash(int key, int tableSize) {

	        int sum = 0;

	        while (key > 0) {
	            sum += key % 100;  
	            key = key / 100;  
	        }

	        return sum % tableSize;
	    }

	    public static void main(String[] args) {

	        int tableSize = 100;

	        int[] keys = {1234, 5678, 2468, 1357, 9876};

	        for (int key : keys) {
	            int index = foldingHash(key, tableSize);
	            System.out.println("Key: " + key + " -> Index: " + index);
	        }
	    }
	}
