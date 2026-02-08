/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package dataStructures;

import Exceptions.*;

public class OrderedDoubleList<K extends Comparable<K>, V>
	implements OrderedDictionary<K , V> {

    /**
	 * Serial Version UID of the Class
	 */
    static final long serialVersionUID = 0L;
    
	/**
     *  Node at the head of the list.
     */
	protected DoubleListNode<Entry<K,V>> head;

    /**
     * Node at the tail of the list.
     */
	protected DoubleListNode<Entry<K,V>> tail;

    /**
     * Number of elements in the list.
     */
	protected int currentSize;
	
    /**
     * Constructor of an empty ordered double linked list.
     * head and tail are initialized as null.
     * currentSize is initialized as 0.
     */
	public OrderedDoubleList() {
		head=null;
		tail=null;
		currentSize=0;
	}

    /**
     * Inserts the Entry element before node after.
     * Precondition: after is not the head of the ordered double list.
     * @param element - Entry to be inserted
     * @param after - Node to be next to the new node  
     */
	protected void addBeforeNode(Entry<K,V> element, DoubleListNode<Entry<K,V>> after){
        DoubleListNode<Entry<K,V>> newElement = new DoubleListNode<>(element);
        DoubleListNode<Entry<K,V>> before = after.getPrevious();
        if(before != null)
            before.setNext(newElement);
        else
            head = newElement;
        after.setPrevious(newElement);
        newElement.setPrevious(before);
        newElement.setNext(after);
        currentSize++;
	}
	
    /**
     * Inserts the Entry element at the first position in the list.
     * @param element - Entry to be inserted
     */
    protected void addFirst( Entry<K,V> element )
    {
        DoubleListNode<Entry<K,V>> newNode = new DoubleListNode<Entry<K,V>>(element, null, head);
        if ( this.isEmpty() )
            tail = newNode;
        else
            head.setPrevious(newNode);
        head = newNode;
        currentSize++;
    }


    /**
     * Inserts the Entry element at the last position in the list.
     * @param element - Entry to be inserted
     */
    protected void addLast( Entry<K,V> element )
    {
        DoubleListNode<Entry<K,V>> newNode = new DoubleListNode<Entry<K,V>>(element, tail, null);
        if( this.isEmpty() )
            head = newNode;
        else
            tail.setNext(newNode);
        tail = newNode;
        currentSize++;
    }

	@Override
    public Entry<K, V> maxEntry() throws EmptyDictionaryException {
		//TODO: Left as an exercise.
        if (this.isEmpty()) {
            throw new EmptyDictionaryException();
        }
        return tail.getElement();
	}

    @Override
	public Entry<K, V> minEntry() throws EmptyDictionaryException {
		//TODO: Left as an exercise.
        if (this.isEmpty()) {
            throw new EmptyDictionaryException();
        }
        return head.getElement();
	}

    /**
     * Returns the node with the Entry with Key key
     * in the list, if the list contains this entry.
     * Otherwise, returns null.
     * @param key - Key of type K to be searched
     * @return DoubleListNode<E> where the Entry with key was found, or the one with the key immmediately after 
     */
	protected DoubleListNode<Entry<K,V>> findNode (K key){
        DoubleListNode<Entry<K,V>> node = head;
        while(node!=null && key.compareTo(node.getElement().getKey())!=0){
            node = node.getNext();
        }
        return node; //could be null
	}
	
    @Override
	public V find(K key) {
		DoubleListNode<Entry<K,V>> node = findNode(key);
		//TODO: Left as an exercise.
        if(node == null || key.compareTo(node.getElement().getKey())!=0)
            return null;
        else
            return node.getElement().getValue();
	}


	@Override
	public V insert(K key, V value) {

		DoubleListNode<Entry<K,V>> node = findNode(key);
		if ((node!=null) && (node.getElement().getKey().compareTo(key)==0)){
			//TODO: Left as an exercise.
            V oldValue = node.getElement().getValue();
            node.setElement(new EntryClass<K, V>(key, value));
			return oldValue;
		}
		else { 
		    Entry<K,V> newNode = new EntryClass<K, V>(key, value); //Entry<K, V>
		    //recommended: re-use addFirst, addLast and addBeforeNode
            //TODO: Left as an exercise.
            if(isEmpty() || key.compareTo(head.getElement().getKey()) < 0)
                addFirst(newNode);
            else if(key.compareTo(tail.getElement().getKey()) > 0)
                addLast(newNode);
            else{
                DoubleListNode<Entry<K, V>> nextNode = head.getNext();
                while (key.compareTo(nextNode.getElement().getKey()) > 0)
                    nextNode = nextNode.getNext();
                addBeforeNode(newNode, nextNode);

            }
            return value;
		}


	}
	
	@Override
    public boolean isEmpty() {
	
		return currentSize==0;
	}

    @Override
	public Iterator<Entry<K, V>> iterator() {
		return new DoubleListIterator<>(head, tail);
	}

    /**
     * Removes the first node in the list.
     * Pre-condition: the list is not empty.
     */
    protected void removeFirstNode( )
    {
        head = head.getNext();
        if ( head == null )
            tail = null;
        else
            head.setPrevious(null);
        currentSize--;
    }


    /**
     * Removes and returns the value at the first entry in the list.
     */
    protected V removeFirst( ) throws EmptyDictionaryException
    {
        if ( this.isEmpty() )
            throw new EmptyListException();

        V value = head.getElement().getValue();
        this.removeFirstNode();
        return value;
    }


    /**
     * Removes the last node in the list.
     * Pre-condition: the list is not empty.
     */
    protected void removeLastNode( )
    {
        tail = tail.getPrevious();
        if( tail == null )
            head = null;
        else
            tail.setNext(null);
        currentSize--;
    }


    /**
     * Removes and returns the value at the last entry in the list.
     */
    protected V removeLast( ) throws EmptyDictionaryException
    {
        if ( this.isEmpty() )
            throw new EmptyDictionaryException();

        V value = tail.getElement().getValue();
        this.removeLastNode();
        return value;
    }

    /**
     * Removes the specified node from the list.
     * Pre-condition: the node is neither the head nor the tail of the list.
     * @param node - middle node to be removed
     */
    protected void removeMiddleNode( DoubleListNode<Entry<K,V>> node )
    {
        //TODO: Left as an exercise.
        DoubleListNode<Entry<K,V>> prevNode = node.getPrevious();
        DoubleListNode<Entry<K,V>> nextNode = node.getNext();
        prevNode.setNext(nextNode);
        nextNode.setPrevious(prevNode);

        currentSize--;

    }

    @Override
    public V remove(K key) {
		DoubleListNode<Entry<K,V>> node = findNode(key);
		if ((node == null) || (node.getElement().getKey().compareTo(key)!=0))
			return null;
		else {
			//TODO: Left as an exercise.
            V value = node.getElement().getValue();
            if(node == head)
                removeFirst();
            else if(node == tail)
                removeLast();
            else {
                removeMiddleNode(node);
            }
            return value;
        }
	}

    @Override
	public int size() {
		return currentSize;
	}

}