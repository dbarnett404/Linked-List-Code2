public class Node<T> {
    private T data;           // Generic data type for flexibility
    private Node<T> next;     // Reference to the next node
    
    // Constructor
    public Node(T data) {
        this.data = data;
        this.next = null;
    }
    
    // Getters and Setters
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    public Node<T> getNext() { return next; }
    public void setNext(Node<T> next) { this.next = next; }
}
