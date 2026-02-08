
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;

import dataStructures.*;

/**
 * A Class that implements the Station Interface, and supports the operations behind each Station.
 */
public class StationClass implements Station {

    /**
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     * Name of the Station
     */
    String name;

    /**
     * Dictionary of the Trains that pass through the Station, ordered by departure Time (Time / Train number / Time)
     */
    Dictionary<Time, AVLTree<Integer, Time>> trains;

    /**
     * Constructor to the StationClass
     * @param name station name
     * @pre name != null
     */
    public StationClass(String name) {
        this.name = name;
        trains = new AVLTree<>();
    }

    public String getName() {
        return name;
    }

    public void addTrain(Time time, Schedule schedule) {
        AVLTree<Integer, Time> t = trains.find(time);
        if(t == null) {
            AVLTree<Integer, Time> t2 = new AVLTree<>();
            t2.insert(schedule.getNumOfTrain(), time);
            trains.insert(time, t2);
        }
        trains.find(time).insert(schedule.getNumOfTrain(), time);
    }

    public void removeTrain(Time time, Schedule schedule) {
        AVLTree<Integer, Time> t = trains.find(time);
        if(t != null)
            trains.find(time).remove(schedule.getNumOfTrain());
    }

    public Iterator<Entry<Time, AVLTree<Integer, Time>>> getTrainsIterator() {
        return trains.iterator();
    }

}
