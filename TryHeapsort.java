import java.util.Arrays;
public class TryHeapsort {
    private int[] heap ;
    private int size;
    public void Heap(int capacity ){
        heap = new int[capacity];
        size = 0;
    }
    public void insert(int Node){
        heap[size] = Node;
        heapifyUp(size);
        size++;
    }

    private void heapifyUp(int index) {
        int parent = (index-1)/2;
        while(index > 0 && heap[index]>heap[parent]) {
            int temp = heap[index];
            heap[index]= heap[parent];
            heap[parent]= temp;

            index= parent;
            parent =(index -1)/2;

        }
    }

    public void buildHeapBottomUp(int[] arr){

        heap = arr;
        size= arr.length;

        for (int i =(size/2)-1;i>=0;i--){
            heapifyDown(i);
        }
    }

    private void heapifyDown(int index) {

        int largest = index;
        int left = 2*index+1;
        int right =2*index+2;

        if (left <size && heap[left] > heap[largest]) {
            largest = left;
        }
        if (right < size && heap[right]> heap[largest]){
            largest = right;
        }

        if( largest != index){
            int temp = heap[index];
            heap[index]= heap[largest];
            heap[largest] = temp;

            heapifyDown(largest);
        }
    }

    // Heap sort
    public void heapSort(){
        for (int i = size-1; i>0; i--){
            int temp = heap[0];
            heap[0] =heap[i];
            heap[i] =temp;
            size--;

            heapifyDown(0);
        }
    }
}
