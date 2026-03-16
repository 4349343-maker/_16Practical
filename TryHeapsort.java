public class TryHeapsort {

    private String[] heap;
    private int size;

    // Constructor
    public TryHeapsort(int capacity){
        heap = new String[capacity];
        size = 0;
    }

    // Insert (top-down heap)
    public void insert(String node){
        heap[size] = node;
        heapifyUp(size);
        size++;
    }

    private void heapifyUp(int index){

        int parent = (index - 1) / 2;

        while(index > 0 && heap[index].compareTo(heap[parent]) > 0){

            String temp = heap[index];
            heap[index] = heap[parent];
            heap[parent] = temp;

            index = parent;
            parent = (index - 1) / 2;
        }
    }

    // Bottom-up heap
    public void buildHeapBottomUp(String[] arr){

        heap = arr;
        size = arr.length;

        for(int i = (size/2) - 1; i >= 0; i--){
            heapifyDown(i);
        }
    }

    private void heapifyDown(int index){

        int largest = index;
        int left = 2*index + 1;
        int right = 2*index + 2;

        if(left < size && heap[left].compareTo(heap[largest]) > 0){
            largest = left;
        }

        if(right < size && heap[right].compareTo(heap[largest]) > 0){
            largest = right;
        }

        if(largest != index){

            String temp = heap[index];
            heap[index] = heap[largest];
            heap[largest] = temp;

            heapifyDown(largest);
        }
    }

    // Heap sort
    public void heapSort(){

        int originalSize = size;

        for(int i = size - 1; i > 0; i--){

            String temp = heap[0];
            heap[0] = heap[i];
            heap[i] = temp;

            size--;
            heapifyDown(0);
        }

        size = originalSize;
    }

    public String[] getHeap(){
        return heap;
    }
}