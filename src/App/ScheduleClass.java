
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;

import dataStructures.*;

/**
 * A Class that implements the Interface Schedule, and supports the operations behind each Schedule.
 */
public class ScheduleClass implements Schedule{

    /**
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     * Number of Trains in the Schedule
     */
    int numOfTrain;

    /**
     * Number of Stations in the Schedule
     */
    int numOfStations;

    /**
     * Dictionary of the Station's names and the Time that the Train passes through them
     */
    Dictionary<String, Time> stationAndTime;

    /**
     * List of entries of Stations and the Time the Train passes through them
     */
    List<Entry<Station, Time>> stationsInOrder;

    /**
     * Constructor to the ScheduleClass
     * @param numId train id
     * @pre numId != null
     */
    @SuppressWarnings("unchecked")
    public ScheduleClass(int numId, Railway belongingRailway) {
        this.numOfTrain = numId;
        numOfStations = 0;
        stationAndTime = new SepChainHashTable<>();
        stationsInOrder = new DoubleList<>();
    }

    public int getNumOfTrain() { return numOfTrain; }

    public int getNumOfStations() { return numOfStations; }

    public Time getStationTime(Station station) {
        return stationAndTime.find(station.getName().toUpperCase());
    }

    public void addToSchedule(Station station, Time time){
        stationAndTime.insert(station.getName().toUpperCase(), time);
        stationsInOrder.addLast(new EntryClass<>(station, time));
        numOfStations++;
    }

    public Station getInicialStation(){ return stationsInOrder.getFirst().getKey(); }

    public Time getInicialTime(){ return stationsInOrder.getFirst().getValue(); }

    public Time getTimeOfStation(Station station) { return stationAndTime.find(station.getName().toUpperCase()); }

    public boolean hasStations(Station a, Station b) {
        return stationAndTime.find(a.getName().toUpperCase()) != null
                && stationAndTime.find(b.getName().toUpperCase()) != null;
    }

    public Iterator<Entry<Station, Time>> getSchedule(){ return stationsInOrder.iterator(); }


}
