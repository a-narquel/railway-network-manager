/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package dataStructures;

public class SepChainHashTable<K extends Comparable<K>, V> 
    extends HashTable<K,V> 
{ 
	/**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

	/**
	 * The array of dictionaries.
	 */
    protected Dictionary<K,V>[] table;

    @SuppressWarnings("unchecked")
    public SepChainHashTable(int capacity )
    {
        int arraySize = HashTable.nextPrime((int) (1.1 * capacity));
        // Compiler gives a warning.
        table = (Dictionary<K,V>[]) new Dictionary[arraySize];

        for ( int i = 0; i < arraySize; i++ )
            table[i] = new OrderedDoubleList<K,V>();

        maxSize = capacity;
        currentSize = 0;
    }                                      


    public SepChainHashTable( )
    {
        this(DEFAULT_CAPACITY);
    }                                                                

    /**
     * Returns the hash value of the specified key.
     * @param key to be encoded
     * @return hash value of the specified key
     */
    protected int hash( K key )
    {
        return Math.abs( key.hashCode() ) % table.length;
    }

    @Override
    public V find( K key ) {return table[ this.hash(key) ].find(key);}

    @SuppressWarnings("unchecked")
    protected void rehash(){
        Dictionary<K,V> tmp[] = new Dictionary[HashTable.nextPrime(2 * table.length)];
        for ( int i = 0; i < tmp.length; i++ ) {
            tmp[i] = new OrderedDoubleList<K, V>();
        }
        for (int j = 0; j < table.length; j++) {
            Iterator it = table[j].iterator();
            while (it.hasNext()) {
                Entry<K, V> entry = (Entry<K, V>) it.next();
                tmp[j].insert(entry.getKey(), entry.getValue());
            }
        }
        table = tmp;
    }

    @Override
    public V insert( K key, V value )
    {
        if ( this.isFull() )
            this.rehash();
        V oldValue = table[this.hash(key)].insert(key, value);
        if(oldValue == null)
            currentSize++;
        return oldValue;
    }

    @Override
    public V remove( K key )
    {
        int pos = hash( key );
        V value = table[pos].remove(key);
        if(value == null)
            currentSize--;
        return value;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Iterator<Entry<K,V>> iterator( )
    {
        OrderedDictionary<K,V> allElements = new OrderedDoubleList<>();
        for ( int i = 0; i < table.length; i++ ){
            Iterator it = table[i].iterator();
            while ( it.hasNext() ){
                Entry<K,V> entry = (Entry<K,V>) it.next();
                allElements.insert(entry.getKey(), entry.getValue());
            }
        }
        return allElements.iterator();
    } 
}

