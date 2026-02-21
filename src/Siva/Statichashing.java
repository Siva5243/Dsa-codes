package Siva;

import java.util.LinkedList;

class Statichashing {

    int size;
    LinkedList<Integer>[] table;

    Statichashing(int size) {
        this.size = size;
        table = new LinkedList[size];

        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    int hashFunction(int key) {
        return key % size;
    }

    void insert(int key) {
        int index = hashFunction(key);
        table[index].add(key);
    }

  
    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(i + " : ");
            for (int key : table[i]) {
                System.out.print(key + " -> ");
            }
            System.out.println("NULL");
        }
    }

    public static void main(String[] args) {

        Statichashing ht = new Statichashing(5);

        ht.insert(10);
        ht.insert(15);
        ht.insert(20);
        ht.insert(25);
        ht.insert(30);

        ht.display();
    }
}
