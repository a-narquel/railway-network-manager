/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package dataStructures;

import Exceptions.*;

public interface TwoWayIterator<E> extends Iterator<E>
{

    /**
     * Returns true if previous would return an element 
     * rather than throwing an exception.
     * @return true iff the iteration has more elements in the reverse direction
     */
    boolean hasPrevious( );

    /**
     * Returns the previous element in the iteration.
     * @return previous element in the iteration
     * @throws NoSuchElementException - if call is made without verifying pre-condition
     */
    E previous( ) throws NoSuchElementException;

    /**
     * Restarts the iteration in the reverse direction.
     * After fullForward, if the iteration is not empty,
     * previous will return the last element in the iteration.
     */
    void fullForward( );

}
