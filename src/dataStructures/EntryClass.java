/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package dataStructures;

public class EntryClass<K, V> implements Entry<K, V> {

	/**
	 * Serial Version UID of the Class
	 */
	static final long serialVersionUID = 0L;

	/**
	 * Key of the Entry
	 */
	protected K key;

	/**
	 * Value of the entry
	 */
	protected V value;

	/**
	 * Constructor of the Entry, sets key and value.
	 * @param k Key
	 * @param v Value
	 */
	public EntryClass(K k, V v){
		key=k;
		value=v;
	}

	@Override
	public K getKey() {
		return key;
	}

	@Override
	public V getValue() {
		return value;
	}
}
