package Siva;

import java.util.*;

class Node {
    int value;
    int arrayIndex;
    int elementIndex;

    Node(int value, int arrayIndex, int elementIndex) {
        this.value = value;
        this.arrayIndex = arrayIndex;
        this.elementIndex = elementIndex;
    }
}

public class kway {

    public static List<Integer> mergeKSortedArrays(int[][] arr) {
        PriorityQueue<Node> minHeap =
            new PriorityQueue<>((a, b) -> a.value - b.value);

        List<Integer> result = new ArrayList<>();

     
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].length > 0) {
                minHeap.add(new Node(arr[i][0], i, 0));
            }
        }

     
        while (!minHeap.isEmpty()) {
            Node curr = minHeap.poll();
            result.add(curr.value);

            int nextIndex = curr.elementIndex + 1;
            if (nextIndex < arr[curr.arrayIndex].length) {
                minHeap.add(new Node(
                    arr[curr.arrayIndex][nextIndex],
                    curr.arrayIndex,
                    nextIndex
                ));
            }
        }

        return result;
    }

    public static void main(String[] args) {

       
        int[][] arr = {
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9},
            {0, 10, 11},
            {12, 13, 14}
        };

        System.out.println(mergeKSortedArrays(arr));
    }
}
