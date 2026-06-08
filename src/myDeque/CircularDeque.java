package myDeque;

public class CircularDeque<T> {
    
    private T[] deque; // The circular array to store deque elements
    private int front;  // Index of the front of the deque
    private int rear;   // Index of the rear of the deque
    private int size;   // Current number of elements in the deque
    private final int capacity; // Maximum capacity of the deque
    
    //constructor
    @SuppressWarnings("unchecked")
    public CircularDeque(int capacity) {
    	if (capacity <= 0) {
    		throw new IllegalArgumentException("Capacity must be greater than 0.");
    	}
    	
    	this.capacity = capacity;
    	deque = (T[]) new Object[capacity];
    	front = 0;
    	rear = 0;
    	size = 0;
    }
    
    // insert element at the front using circular wrap around
    public void addFront(T element) {
    	if (size == capacity) {
    		throw new IllegalStateException("Deque is full.");
    	}
    	
    	front = (front - 1 + deque.length) % deque.length;
    	deque[front] = element;
    	size++;
    }
    
    // insert element at the rear using circular wrap around
    public void addRear(T element) {
    	if (size == capacity) {
    		throw new IllegalStateException("Deque is full.");
    	}
    	 
    	deque[rear] = element;
    	rear = (rear + 1) % deque.length;
    	size++;
    }
    
    // move front forward and return front element
    public T removeFront() {
    	if (size == 0) {
    		throw new IllegalStateException("Deque is empty.");
    	}
    	
    	T value = deque[front];
    	front = (front + 1) % deque.length;
    	size--;
    	return value;
    }
    
    // move rear backward then return that element
    public T removeRear() {
    	if (size == 0) {
    		throw new IllegalStateException("Deque is empty.");
    	}
    	
    	rear = (rear - 1 + deque.length) % deque.length; 
    	T value = deque[rear];
    	size--;
    	return value;
    }
    
    // return element at the front
    public T peekFront() {
    	if (size == 0) {
    		throw new IllegalStateException("Deque is empty.");
    	}
    	
    	return deque[front];
    }
    
    // return element at the rear
    public T peekRear() {
    	if (size == 0) {
    		throw new IllegalStateException("Deque is empty.");
    	}
    	
    	int index = (rear - 1 + deque.length) % deque.length;
    	return deque[index];
    }
    
    // check if the deque is empty
    public boolean isEmpty() {
    	return (size == 0);
    }
    
    // check if the deque is full
    public boolean isFull() {
    	return (size == capacity);
    }
    
    // return number of elements in the deque
    public int size() {
    	return size;
    }
    
    // reset the deque to empty
    public void clear() {
    	size = 0;
    	front = 0;
    	rear = 0;
    }
    
    // return string representation of the deque in order from front to rear
    @Override
    public String toString() {
    	return "CircularDeque [deque=" + java.util.Arrays.toString(deque)
        + ", front=" + front
        + ", rear=" + rear
        + ", size=" + size
        + ", capacity=" + capacity + "]";
    }
}

