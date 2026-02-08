
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;
import dataStructures.*;

import java.io.Serializable;

/**
 * Interface that supports the StationClass Class.
 */
public interface Station extends Serializable{

    /**
     * Returns the name of the station.
     * @return name of the station
     */
    String getName();

    /**
     * Inserts a new Train to the "trains"
     * @param time departure Time of the station
     * @param schedule schedule of the train to add (where to get the train number)
     * @pre time != null && schedule != schedule
     */
    void addTrain(Time time, Schedule schedule);

    /**
     * Removes a Train from "trains"
     * @param time departure Time of the station
     * @param schedule schedule of the train to remove (where to get the train number)
     * @pre time != null && schedule != schedule
     */
    void removeTrain(Time time, Schedule schedule);

    /**
     * Returns the Iterator with all the Trains that pass through the Station
     * @return Iterator < Entry < Time, AVLTree < Integer , Time > > >
     * @pre time != null && schedule != schedule
     */
    Iterator<Entry<Time, AVLTree<Integer, Time>>> getTrainsIterator();
}
