package dataStructures;

import Exceptions.*;

public interface OrderedDictionary<K extends Comparable<K>, V> 
    extends Dictionary<K,V>
{                                                                   

    /**
     * Returns the entry with the smallest key in the dictionary.
     *
     * @return
     * @throws EmptyDictionaryException
     */
    Entry<K,V> minEntry( ) throws EmptyDictionaryException;

    /**
     * Returns the entry with the largest key in the dictionary.
     *
     * @return
     * @throws EmptyDictionaryException
     */
    Entry<K,V> maxEntry( ) throws EmptyDictionaryException;

} 

