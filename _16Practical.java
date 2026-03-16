/**
 * Nkila Thandolwam
 * Student number: 4349343
 * Practical 6 Term 1
 * Thank you ...... :) */

import java.util.Arrays;

public class _16Practical {

    public static void main(String[] args) {

        String[] words = {"banana","grape","apple","orange","pear","kiwi","melon"};

        System.out.println("Before heap operations:");
        System.out.println(Arrays.toString(words));

        TryHeapsort topDownHeap = new TryHeapsort(words.length);

        long startTop = System.nanoTime();

        for(String word : words){
            topDownHeap.insert(word);
        }

        long endTop = System.nanoTime();

        long topDownTime = endTop - startTop;

        System.out.println("Top-Down Heap Build Time: " + topDownTime + " ns");


        String[] wordsCopy = Arrays.copyOf(words, words.length);

        TryHeapsort bottomUpHeap = new TryHeapsort(wordsCopy.length);

        long startBottom = System.nanoTime();

        bottomUpHeap.buildHeapBottomUp(wordsCopy);

        long endBottom = System.nanoTime();

        long bottomUpTime = endBottom - startBottom;

        System.out.println("Bottom-Up Heap Build Time: " + bottomUpTime + " ns");

        // Call heapSort on the bottom-up heap
        bottomUpHeap.heapSort();

        // Display sorted contents
        System.out.println("After heap sort:");
        System.out.println(Arrays.toString(bottomUpHeap.getHeap()));
    }
}
