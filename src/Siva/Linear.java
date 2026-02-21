package Siva;

public class Linear {
	
	    int[] table;
	    int size;
	    Linear(int size) {
	        this.size = size;
	        table = new int[size];
	        for (int i = 0; i < size; i++)
	            table[i] = -1;   // -1 means empty
	    }
	    int hash(int key) {
	        return key % size;
	    }

	    void insert(int key) {
	        int index = hash(key);

	        while (table[index] != -1) {
	            index = (index + 1) % size;
	        }
	        table[index] = key;
	    }
	    void display() {
	        for (int i = 0; i < size; i++) {
	            System.out.println(i + " : " + table[i]);
	        }
	    }

	    public static void main(String[] args) {

	        Linear ht = new Linear(10);

	        ht.insert(23);
	        ht.insert(43);
	        ht.insert(13);
	        ht.insert(27);
	        ht.insert(33);

	        ht.display();
	    }
	}

