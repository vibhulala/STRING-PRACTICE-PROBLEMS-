class MyCircularQueue {

    int[] arr;
    int front;
    int rear;
    int size;
    int capacity;

    public MyCircularQueue(int k) {
        // this is when queue is initialized.
       arr = new int[k];
       capacity = k;
       front=0;
       rear=-1;
       size= 0; 
    }
    
    public boolean enQueue(int value) {
        //we push the element in queue on rear position

        // ede case
        if(isFull()){
            return false;
        }
        // rear position formula
        rear= (rear+1) % capacity;
        arr[rear] = value;
        size++;
        return true;
    }
    
    public boolean deQueue() {
        // edge casse when queue is empty
        if(isEmpty()){
            return false;
        }

        front= (front+1) % capacity;
        size--;
        return true;
    }
    
    public int Front() { // returning elemet  from frist positon
     // edge case when queue is empty
    if(isEmpty()){
        return -1;
    }   

   return arr[front];
    }
    
    public int Rear() { // returning element from last position
        // edge case
        if(isEmpty()){
            return-1;
        }
        return arr[rear];
        
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size == capacity;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */