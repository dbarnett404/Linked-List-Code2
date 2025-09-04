import java.util.NoSuchElementException;
import java.util.Objects;

public class DoublyLinkedList<T>{
    private DoublyNode<T> head;
    private DoublyNode<T> tail;
    private int size;
    
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    public boolean isEmpty() { return head == null; }
    public int size() { return size; }
    
    // Getter methods for testing and advanced operations
    public DoublyNode<T> getHead() { return head; }
    public DoublyNode<T> getTail() { return tail; }

    public void add(T data) {
        DoublyNode<T> newNode = new DoublyNode<>(data);
        
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            // Link the new node
            newNode.setPrevious(tail);
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    public void addFirst(T data) {
        DoublyNode<T> newNode = new DoublyNode<>(data);
        
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            // Link the new node
            newNode.setNext(head);
            head.setPrevious(newNode);
            head = newNode;
        }
        size++;
    }

    public void add(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        if (index == 0) {
            addFirst(data);
            return;
        }
        
        if (index == size) {
            add(data);
            return;
        }
        
        DoublyNode<T> newNode = new DoublyNode<>(data);
        DoublyNode<T> current;
        
        // Optimize: choose direction based on index position
        if (index <= size / 2) {
            // Search from head
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }
        } else {
            // Search from tail (more efficient for indices near end)
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.getPrevious();
            }
        }
        
        // Insert before current
        newNode.setNext(current);
        newNode.setPrevious(current.getPrevious());
        current.getPrevious().setNext(newNode);
        current.setPrevious(newNode);
        
        size++;
    }

    public T removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        
        T data = head.getData();
        
        if (head == tail) {  // Only one element
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            head.setPrevious(null);
        }
        
        size--;
        return data;
    }

    public T removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("List is empty");
        }
        
        T data = tail.getData();
        
        if (head == tail) {  // Only one element
            head = null;
            tail = null;
        } else {
            tail = tail.getPrevious();
            tail.setNext(null);
        }
        
        size--;
        return data;
    }

    public T remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        if (index == 0) {
            return removeFirst();
        }
        
        if (index == size - 1) {
            return removeLast();
        }
        
        DoublyNode<T> current;
        
        // Optimize: choose direction based on index position
        if (index <= size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.getPrevious();
            }
        }
        
        T data = current.getData();
        
        // Update links to bypass the current node
        current.getPrevious().setNext(current.getNext());
        current.getNext().setPrevious(current.getPrevious());
        
        size--;
        return data;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        DoublyNode<T> current;
        
        // Optimize: choose direction based on index position
        if (index <= size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.getPrevious();
            }
        }
        
        return current.getData();
    }

    public T set(int index, T data) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        
        DoublyNode<T> current;
        
        if (index <= size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.getNext();
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.getPrevious();
            }
        }
        
        T oldData = current.getData();
        current.setData(data);
        return oldData;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        
        System.out.print("Head <-> ");
        DoublyNode<T> current = head;
        while (current != null) {
            System.out.print(current.getData());
            if (current.getNext() != null) {
                System.out.print(" <-> ");
            }
            current = current.getNext();
        }
        System.out.println(" <-> null");
    }

    public void displayReverse() {
        if (isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        
        System.out.print("null <-> ");
        DoublyNode<T> current = tail;
        while (current != null) {
            System.out.print(current.getData());
            if (current.getPrevious() != null) {
                System.out.print(" <-> ");
            }
            current = current.getPrevious();
        }
        System.out.println(" <-> Tail");
    }

    public int indexOf(T data) {
        DoublyNode<T> current = head;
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

    public void reverse() {
        if (isEmpty() || head == tail) {
            return;  // Empty or single element
        }
        
        DoublyNode<T> current = head;
        DoublyNode<T> temp;
        
        // Swap next and previous for all nodes
        while (current != null) {
            temp = current.getNext();
            current.setNext(current.getPrevious());
            current.setPrevious(temp);
            current = temp;
        }
        
        // Swap head and tail
        temp = head;
        head = tail;
        tail = temp;
    }
}