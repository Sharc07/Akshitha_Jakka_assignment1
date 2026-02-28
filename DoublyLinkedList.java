import java.util.Iterator;
import java.util.ArrayList;

public class DoublyLinkedList<T> implements List<T> {
	private Node head, tail;
	private int numberOfElements;

	public DoublyLinkedList() {
		head = null;
		tail = null;
		numberOfElements = 0;
	}
	
	@Override
	public void addLast(T item) {
		// TODO 
		Node newNode = new Node(item, null, tail);
		
		if(tail != null) {
		    
		    tail.next = newNode; // up next
		}
		
		tail = newNode; // newNode = end
		
		if(head == null) {
		    
		    head = newNode; //empty
		}
		
		numberOfElements++;
	}

	@Override
	public void addFirst(T item) {
		// TODO 
		Node newNode = new Node(item, head, null); //data, next, prev
		
		if(head != null) {
		    
		    head.previous = newNode; //update prev
		}
		
		head = newNode; //update head, newNode = first node
		
		if(tail == null) {
		    
		    tail = newNode; //empty
		}
		
		numberOfElements++;
	}

	@Override
	public T get(int position) {
		// TODO
		//position validation
		if(position < 0 || position >= numberOfElements || head == null) {
		    
		    return null;
		}
		
		Node current = head;
		
		for(int i = 0; i < position; i++) {
		    
		    current = current.next;
		}
		
		return current.data; // return data
	}

	@Override
	public void print() {
		// TODO
		Node current = head; // start head
		
		while(current != null) {
		    
		    System.out.print(current.data + " ");
		    current = current.next;
		}
		
		System.out.println(); // next
	}

	@Override
	public void printBackwards() {
		// TODO 
		Node current = tail; // start tail
		
		while(current != null) {
		    
		    System.out.print(current.data + " ");
		    current = current.previous; // previous
		}
		
		System.out.println();
	}

	@Override
	public boolean remove(T item) {
		// TODO 
	    Node current = head;
	    
	    //find Node
	    while(current != null) {
	        
	        if((current.data == null && item == null) || (current.data != null && current.data.equals(item))) {
	            
	            if(current == head) {
	                
	                head = current.next;
	                
                    if (head != null) {
                        
                        head.previous = null;
                    
                    } 
                    else { 
                        
                        tail = null;
                    
                    }
	            }
	            else if (current == tail) {
	                
                    tail = current.previous;
                    tail.next = null;
                
                }
                else {
                    
                current.previous.next = current.next;
                current.next.previous = current.previous;
                
                }
                
                numberOfElements--; 
                return true;
	        }
	        current = current.next;
	        
	    }
		return false;
	}

	@Override
	public boolean isEmpty() {
		// TODO 
		return numberOfElements == 0; 
	}

	@Override
	public int getLength() {
		// TODO 
	    return numberOfElements;
	}
	
	/** 
	 * Inner class representing a node in the linked list
	 */

	private class Node
	{
		private T data;
		private Node next, previous;

		private Node(T data) {
			this(data,null,null);
		}

		private Node (T data, Node next, Node prev) {
			this.data = data;
			this.next = next;
			this.previous = prev;
		}
	}
	
	private class DoublyLinkedListIterator implements Iterator<T> {
        private Node current;

        public DoublyLinkedListIterator() {
            
            current = head; //head
            
        }

        @Override
        public boolean hasNext() {
            
            return current != null; // true if more elements
            
        }

        @Override
        public T next() {
            
            T data = current.data;
            current = current.next; // move forward
            return data;
            
        }

        @Override
        public void remove() {
            
            throw new UnsupportedOperationException();
            
        }
}


public Iterator<T> iterator() {
    
    return new DoublyLinkedListIterator(); 
}
	


}

