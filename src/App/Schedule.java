
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;

import java.io.Serializable;
import dataStructures.*;

/**
 * The Interface that supports the ScheduleClass Class.
 */
public interface Schedule extends Serializable {

    /**
     * Returns the train's ID.
     * @return train's ID
     */
    int getNumOfTrain();

    /**
     * Returns the number of stations on the Schedule.
     * @return number of stations
     */
    int getNumOfStations();

    /**
     * Returns the Time of a specific Station of the Schedule
     * @param station of which it will return the Time
     * @return departure Time of that station
     * @pre station != null
     */
    Time getStationTime(Station station);

    /**
     * Adds a station and respective time to the Schedule implemented as a Dictionary.
     * @param station station
     * @param time time at the station
     * @pre station != null && time != null
     */
    void addToSchedule(Station station, Time time);

    /**
     * Returns the initial station of the Schedule.
     * @return initial station
     */
    Station getInicialStation();

    /**
     * Returns the departure time from the initial station of the Schedule.
     * @return departure time
     */
    Time getInicialTime();

    /**
     * Checks if the Schedule has both stations given.
     * @param a station
     * @param b station
     * @return true if both the stations belong to the Schedule, false otherwise.
     * @pre a != null && b != null
     */
    boolean hasStations(Station a, Station b);

    /**
     * Returns the time when the train is at a specific station.
     * @param station station
     * @return time of the station
     * @pre station != null
     */
    Time getTimeOfStation(Station station);

    /**
     * Returns a Iterator of Entries from the Dictionary of stations and respective time.
     * @return Iterator of Entries with stations and time
     */
    Iterator<Entry<Station, Time>> getSchedule();

}
