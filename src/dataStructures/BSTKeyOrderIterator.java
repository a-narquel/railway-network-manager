/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package dataStructures;

import Exceptions.*;

class BSTKeyOrderIterator<K,V> implements Iterator<Entry<K,V>> {

	/**
	 * Serial Version UID of the Class
	 */
	static final long serialVersionUID = 0L;

	/**
	 * Root Node
	 */
	protected BSTNode<Entry<K,V>> root;

	/**
	 * Stack of Nodes to Iterate
	 */
	protected Stack<BSTNode<Entry<K,V>>> p;


	BSTKeyOrderIterator(BSTNode<Entry<K,V>> root){
		this.root=root;
		rewind();
	}
	
	private void pushPathToMinimum(BSTNode<Entry<K,V>> node) {
		while(node!=null){
			p.push(node);
			node=node.getLeft();
		}
	}

	public boolean hasNext(){
		 return !p.isEmpty();
	 }


    public Entry<K,V> next() throws NoSuchElementException {
    	if (!hasNext()) throw new NoSuchElementException();
    	else {
			BSTNode<Entry<K,V>> node = p.pop();
			if(node.getRight()!=null) {
				pushPathToMinimum(node.getRight());
			}
			return node.getElement();
    	}
					
    }

    public void rewind( ){
		p = new StackInList<>();
    	pushPathToMinimum(root);
    }
}
