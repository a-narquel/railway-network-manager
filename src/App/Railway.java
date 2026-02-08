
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;

import Exceptions.*;
import dataStructures.*;
import java.io.Serializable;

/**
 * Interface that supports the RailwayClass.
 */
public interface Railway extends Serializable {

    /**
     * Sets all the Stations of the Railway, keeping them in a global variable
     */
    void setStations(List<Station> stations);

    /**
     * @return the name of the railway.
     */
    String getName();

    /**
     * @return the terminal Stations of the Railway, one in position 0 e the other in position 1
     */
    Station[] getTerminalStations();

    /**
     * Checks if the schedule is valid to add to the OrderedDictionary.
     * If the schedule given is not a terminal station, an exception is thrown.
     * @param schedule Schedule to add
     * @return true if the schedule is valid, false otherwise;
     * @throws InvalidScheduleException
     * @pre schedule != null
     */
    boolean validScheduleToAdd(Schedule schedule)throws InvalidScheduleException;

    /**
     * Adds an Entry to w1Trains or w2Trains, depending on the direction of the train.
     * @param schedule Schedule to add
     * @pre schedule != null
     */
    void addSchedule(Schedule schedule);

    /**
     * Removes an Entry from w1Trains or w2Trains, using the time to get it from the OrderedDictionary.
     * @param firstStation Initial Station
     * @param time initial time
     * @throws ScheduleDoesntExistException
     * @pre firstStation != null && time != null
     */
    Schedule removeSchedule(Station firstStation, Time time)throws ScheduleDoesntExistException;

    /**
     * returns the bestSchedule based on 2 stations (the first and last stations), and an expected arrival time to the
     * last station. Throws an exception.
     * @param firstStation initial station of the trip
     * @param finalStation final station of the trip
     * @param time expected arrival time
     * @return the best Schedule based on the information given.
     * @throws StationNotInRailwayException
     * @throws ImpossibleWayException
     * @pre firstStation != null && finalStation != null && time != null
     */
    Schedule getBestSchedule(Station firstStation, Station finalStation, Time time)
            throws StationNotInRailwayException, ImpossibleWayException;

    /**
     * returns an Iterator of Entry < Time,Schedule > of w1Trains or w2Trains, depending on the initialStation,
     * returns null if the "initialStation" is not a terminal Station.
     * @param initialStation schedule's initial station
     * @return Iterator of Entries < Time, Schedule >
     * @pre initialStation != null
     */
    Iterator<Entry<Time, Schedule>> getScheduleIterator(Station initialStation) ;

    /**
     * returns an Iterator of Entry < Station > of all the stations of the Railway.
     * @return Iterator of Entries < Station >
     */
    Iterator<Station> getStationsIterator();
}
