package Siva;

public class Midsquare {
	

	    static int midSquare(int key, int tableSize) {
	        int square = key * key;
	        int middle = (square / 10) % 100; 
	        return middle % tableSize;
	    }

	    public static void main(String[] args) {
	        int key = 123;
	        int tableSize = 10;

	        System.out.println(midSquare(key, tableSize));
	    }
	}


