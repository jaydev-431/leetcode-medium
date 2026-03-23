class MyCircularQueue {
        int[] arr;
        int rear =-1,front=-1;
        int size;
    public MyCircularQueue(int k) {
         arr = new int[k];
         size = k;
    }
    
    public boolean enQueue(int value) {
        if(isFull()){
            return false;
        }
        //adding for the first time ;
        if(front==-1){
            front=0;
        }
        rear = (rear+1)%size;
        arr[rear] = value;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()){
            return false;
        }
    if(rear==front){
        rear = front = -1;
    }else{
        front = (front+1)%size;
    }
    return true;
    }
    public int Front() {
        if(isEmpty()){
            return -1;
        }
        return arr[front];
    }
    
    public int Rear() {
        if(isEmpty()){
            return -1;
        }
        return arr[rear];
    }
    
    public boolean isEmpty() {
        if(front == -1 && rear ==-1){
            return true;
        }
        return false;
    }
    
    public boolean isFull() {
       if((rear+1)%size == front){
        return true;
       }
       return false;
    }
}