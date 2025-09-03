import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * A generic singly linked list implementation that supports basic operations
 * such as adding, removing, searching, and reversing elements.
 *
 * @param <T> the type of elements held in this list
 */
public class SinglyLinkedList<T>  {
    private Node<T> head; // start of the list
    private Node<T> tail; // end of the list
    private int size; // items count

    // Constructor
    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    // Check if list is empty
    public boolean isEmpty() {
        return head == null;
    }

    
    // Get the size of the list
    public int size() {
        return size;
    }

    // Core Operations
    /**
     * Adds an element to the end of the list.
     */
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    /**
     * Adds an element to the head of the list.
     */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.setNext(head);
            head = newNode;
        }
        size++;
    }

    /**
     * Adds an element at a specific position in the list.
     * @param index
     * @param data
     */
    public void add(int index, T data) {
        // index is within range
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        // Adding at the head
        if (index == 0) {
            addFirst(data);
            return;
        }

        // Adding at the tail
        if (index == size) {
            add(data);
            return;
        }
        
        Node<T> newNode = new Node<>(data);
        Node<T> current = head;
        
        // Navigate to position before insertion point by iterating 
        // through the list starting at the head
        for (int i = 0; i < index - 1; i++) {
            current = current.getNext();
        }
        
        newNode.setNext(current.getNext());
        current.setNext(newNode);
        size++;
    }

    // Removing Elements

    /**
     * Removes the first element from the list.
     * @return
     */
    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        
        T data = head.getData();
        head = head.getNext();
        
        if (head == null) {  // List became empty
            tail = null;
        }
        
        size--;
        return data;
    }

    /**
     * Removes the last element from the list.
     * @return
     */
    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        
        if (head == tail) {  // Only one element
            T data = head.getData();
            head = null;
            tail = null;
            size--;
            return data;
        }
        
        // Find second-to-last node
        Node<T> current = head;
        while (current.getNext() != tail) {
            current = current.getNext();
        }
        T data = tail.getData();
        tail = current;
        tail.setNext(null);
        size--;
        return data;
        return data;
    }

    /**
     * Removes the element at the specified position in the list.
     * @param index
     * @return
     */
    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        if (index == 0) {
            return removeFirst();
        }
        
        Node<T> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.getNext();
        }
        
        Node<T> nodeToRemove = current.getNext();
        T data = nodeToRemove.getData();
        
        current.setNext(nodeToRemove.getNext());
        
        if (nodeToRemove == tail) {  // Removed last element
            tail = current;
        }
        
        size--;
        return data;
    }

    // Searching and Access
    /**
     * Retrieves the element at the specified position in the list.
     * @param index
     * @return
     */
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        
        return current.getData();
    }

    /**
     * Finds the index of the first occurrence of the specified element in the list.
     * @param data
     * @return
     */
    public int indexOf(T data) {
        Node<T> current = head;
        int index = 0;
        
        while (current != null) {
            if (Objects.equals(current.getData(), data)) {
                return index;
            }
            current = current.getNext();

            index++;
        }
        
        return -1;  // Not found
    }

    // Utility Methods
    /**
     * Displays the elements of the list by printing them to standard output.
     * This method does not return a value.
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        
        System.out.print("Head -> ");
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.getData());
            if (current.getNext() != null) {
                System.out.print(" -> ");
            }
            current = current.getNext();
        }
        System.out.println(" -> null");
    }

    /**
     * Reverses the order of the elements in the list.
     */
    public void reverse() {
        if (isEmpty() || head == tail) {
            return;  // Empty list or single element
        }
        
        Node<T> previous = null;
        Node<T> current = head;
        Node<T> next;
        
        tail = head;  // Old head becomes new tail
        
        while (current != null) {
            next = current.getNext();
            current.setNext(previous);
            previous = current;
            current = next;
        }
        
        head = previous;  // Previous becomes new head
    }
}
