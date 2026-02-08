
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;
import Exceptions.*;
import dataStructures.*;
import java.io.Serializable;

/**
 * An Interface that supports the RailwayManagerClass.
 */
public interface RailwayManager extends Serializable {

    /**
     * Inserts a new railway, if already exists a railway with that name throws an exception.
     * @param name station's name
     * @param sts station's names list
     * @pre name != null && sts != null
     */
    void insertRailway(String name, List<String> sts) throws AlreadyExistsException;

    /**
     * Removes a railway from the system, also removes stations from the Station's List, if the only railway using
     * them was the one to remove, and to the stations that won't be removed calls removeTrainsFromStations
     * to remove the schedules of this Railway.
     * @param name railway name
     * @pre name != null
     */
    void removeRailway(String name) throws RailwayDoesntExistException;

    /**
     * Gets a Station Iterator from the railway name.
     * @param name railway's name
     * @return Railway's stations Iterator
     * @pre name != null
     */
    Iterator<Station> checkStations(String name) throws RailwayDoesntExistException;

    /**
     * Adds a new Schedule to a railway given by its name. If the Schedule is not valid, an Exception is thrown.
     * @param railwayName railway's name
     * @param numOfTrain train/schedule's ID
     * @param times Time's List
     * @param sts Station's List
     * @throws InvalidScheduleException
     * @throws RailwayDoesntExistException
     * @pre railwayName != null && numOfTrain != null && times.size() > 0 && sts.size() > 0
     */
    void insertSchedule(String railwayName, int numOfTrain, List<Time> times, List<String> sts)
            throws InvalidScheduleException, RailwayDoesntExistException;

    /**
     * Removes a Schedule from a railway, identified by the first station name and the departure time.
     * If the railway does not exist an exception is thrown. Also, if there is not a Schedule whose departure station
     * and time are, respectively,  firstStationName and time, another exception is thrown.
     * @param railwayName railway's name
     * @param firstStationName departure station's name
     * @param time departure time
     * @throws RailwayDoesntExistException
     * @throws ScheduleDoesntExistException
     * @pre railwayName != null && firstStationName != null && time != null
     */
    void removeSchedule(String railwayName, String firstStationName, Time time)
            throws RailwayDoesntExistException, ScheduleDoesntExistException;

    /**
     * Returns an Iterator of the Schedules belonging to a certain railway, and starting from a station given,
     * and also their departure time. If the station name given is not a terminal station, an exception is thrown.
     * @param railwayName railway's name
     * @param firstStationName first station's name
     * @return an Iterator of Entries < Time , Schedule >
     * @throws RailwayDoesntExistException
     * @throws NotTerminalStationException
     * @pre railwayName != null && firstStationName != null
     */
    Iterator<Entry<Time,Schedule>> checkSchedulesOfRailway(String railwayName, String firstStationName)
            throws RailwayDoesntExistException, NotTerminalStationException;

    /**
     * Returns an Iterator of the Railways that pass through a certain Station, by lexical order
     * @param stationName name of the Station
     * @return an Iterator of Entries < String , Railway >
     * @throws StationDoesNotExistException
     * @pre stationName != null
     */
    Iterator<Entry<String,Railway>> checkRailwaysOfStation(String stationName)
            throws StationDoesNotExistException;

    /**
     * Returns an Iterator of the Trains that pass through a certain Station, by Time order.
     * @param stationName name of the Station
     * @return an Iterator of Entries < Time , AVLTree < Integer, Time > >
     * @throws StationDoesNotExistException
     * @pre stationName != null
     */
    Iterator<Entry<Time, AVLTree<Integer, Time>>> checkTrainsOfStation(String stationName)
            throws StationDoesNotExistException;

    /**
     * Returns the best Schedule to choose given the factors railway, starting and final station, and also the arrival
     * time. If the railway does not exist, an exception is thrown. Also, if the first station does not exist another
     * exception is thrown. Lastly, if the final station does not exist or the trip is impossible to realize based on
     * station and time availability, another exception is thrown.
     * @param railwayName railway's name
     * @param firstStationName first station's name
     * @param finalStationName final station's name
     * @param time arrival time
     * @return a Schedule object
     * @throws RailwayDoesntExistException
     * @throws StationNotInRailwayException
     * @throws ImpossibleWayException
     * @pre railwayName != null && firstStationName != null && finalStationName != null && time != null
     */
    Schedule bestSchedule(String railwayName, String firstStationName, String finalStationName, Time time)
            throws RailwayDoesntExistException, StationNotInRailwayException, ImpossibleWayException;
}
