package Siva;

public class Digit {
	
	    static int digitAnalysis(int key, int tableSize) {

	        int[] pos = {1, 3}; 
	        int index = 0;
	        int place = 1;
	        int i = 0;

	        while (key > 0 && i < pos.length) {
	            int digit = key % 10;

	            if (pos[i] == 0) {
	                index += digit * place;
	                place *= 10;
	                i++;
	            }

	            key = key / 10;
	            pos[i]--;
	        }

	        return index % tableSize;
	    }

	    public static void main(String[] args) {

	        int tableSize = 100;
	        int[] keys = {1234, 5678, 2468, 1357, 9876};

	        for (int key : keys) {
	            int hash = digitAnalysis(key, tableSize);
	            System.out.println("Key: " + key + " -> Index: " + hash);
	        }
	    }
	}

