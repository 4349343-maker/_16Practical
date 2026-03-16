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

    public void build
}
