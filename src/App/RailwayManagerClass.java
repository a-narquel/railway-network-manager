
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;

import dataStructures.*;
import Exceptions.*;

/**
 * A Class that implements the RailwayManager Interface, and supports the main logical connection between the Main Class
 * and the rest of the Classes/Interfaces and Data Structures.
 */
public class RailwayManagerClass implements RailwayManager {

    /**
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     * Dictionary of Railways, uses name in toUppercase() to search
     */
    Dictionary<String, Railway> railways;

    /**
     * Dictionary of Stations, uses name in toUppercase() to search
     */
    Dictionary<String, Station> stations;

    /**
     * Dictionary of the Railways of witch Station (Station's names / Railways' names / Railways)
     */
    Dictionary<String, Dictionary<String, Railway>> stationsAndRailways;


    public RailwayManagerClass() {
        railways = new SepChainHashTable<>();
        stations = new SepChainHashTable<>();
        stationsAndRailways = new SepChainHashTable<>();
    }


    public void insertRailway(String name, List<String> stations) throws AlreadyExistsException {
        if(railways.find(name.toUpperCase()) != null)
            throw new AlreadyExistsException();
        Railway r = new RailwayClass(name);
        r.setStations(addStations(stations, r));
        railways.insert(name.toUpperCase(), r);
    }

    /**
     * Supports the algorithm to add stations to the Station's Ordered Dictionary (stations), used on
     * the method insertRailway. If
     * @param sts station's list
     * @return a List of Station objects
     */
    private List<Station> addStations(List<String> sts, Railway r) {
        List<Station> stations = new DoubleList<>();
        Iterator<String> it = sts.iterator();
        while (it.hasNext()) {
            String stationName = it.next();
            Station st = this.stations.find(stationName.toUpperCase());

            if(st == null){ //creates a new station
                st = new StationClass(stationName);
                this.stations.insert(stationName.toUpperCase(), st);

                Dictionary<String, Railway> tree = new AVLTree<>();
                tree.insert(r.getName().toUpperCase(), r);
                stationsAndRailways.insert(stationName.toUpperCase(), tree);
            } else {  //adds an existent station to this new railway
                stationsAndRailways.find(stationName.toUpperCase()).insert(r.getName().toUpperCase(), r);
            }

            stations.addLast(st);
        }
        return stations;
    }

    public void removeRailway(String railwayName) throws RailwayDoesntExistException{
        Railway r = railways.find(railwayName.toUpperCase());
        if(r == null) throw new RailwayDoesntExistException();
        Iterator<Station> it = r.getStationsIterator();
        while (it.hasNext()) {
            Station s = it.next();
            String stationId = s.getName().toUpperCase();
            stationsAndRailways.find(stationId).remove(railwayName.toUpperCase());
            if (stationsAndRailways.find(stationId).isEmpty()) { //removes the station
                stations.remove(s.getName().toUpperCase());
                stationsAndRailways.remove(s.getName().toUpperCase());
            } else {
                removeTrainsFromStations(s, r);
            }
        }
        railways.remove(railwayName.toUpperCase());
    }

    private void removeTrainsFromStations(Station s, Railway r) {
        Station[] terminalStations = r.getTerminalStations();

        Iterator<Entry<Time, Schedule>> it = r.getScheduleIterator(terminalStations[0]);
        while (it.hasNext()) {
            Entry<Time, Schedule> entry = it.next();
            if(entry.getValue().getStationTime(s) != null)
                s.removeTrain(entry.getValue().getStationTime(s), entry.getValue());
        }
        it = r.getScheduleIterator(terminalStations[1]);
        while (it.hasNext()) {
            Entry<Time, Schedule> entry = it.next();
            if(entry.getValue().getStationTime(s) != null)
                s.removeTrain(entry.getValue().getStationTime(s), entry.getValue());
        }
    }

    public Iterator<Station> checkStations(String name) throws RailwayDoesntExistException{
        Railway r = railways.find(name.toUpperCase());
        if(r == null) throw new RailwayDoesntExistException();
        return r.getStationsIterator();
    }

    public void insertSchedule(String railwayName, int numOfTrain, List<Time> times, List<String> sts)
            throws InvalidScheduleException, RailwayDoesntExistException
    {
        Railway r = railways.find(railwayName.toUpperCase());
        if(r == null) throw new RailwayDoesntExistException();
        Schedule schedule = new ScheduleClass(numOfTrain, r);

        for (int i = 0; i < times.size(); i++) {
            schedule.addToSchedule(stations.find(sts.get(i).toUpperCase()), times.get(i));
        }
        if(r.validScheduleToAdd(schedule)) {
            r.addSchedule(schedule);
            Iterator<Entry<Station,Time>> it = schedule.getSchedule();
            while (it.hasNext()) {
                Entry<Station,Time> entry = it.next();
                entry.getKey().addTrain(entry.getValue(), schedule);
            }
        }

    }

    public void removeSchedule(String railwayName, String firstStationName, Time time)
            throws RailwayDoesntExistException, ScheduleDoesntExistException {
        Railway railway = railways.find(railwayName.toUpperCase());
        if(railway == null) throw new RailwayDoesntExistException();

        Station station = stations.find(firstStationName.toUpperCase());
        if(station == null) throw new ScheduleDoesntExistException();

        Schedule schedule = railway.removeSchedule(station, time);

        Iterator<Entry<Station,Time>> it = schedule.getSchedule();
        while (it.hasNext()) {
            Entry<Station,Time> entry = it.next();
            entry.getKey().removeTrain(entry.getValue(), schedule);
        }
    }

    public Iterator<Entry<Time,Schedule>> checkSchedulesOfRailway(String railwayName, String firstStationName)
            throws RailwayDoesntExistException, NotTerminalStationException {

        Railway railway = railways.find(railwayName.toUpperCase());
        if(railway == null) throw new RailwayDoesntExistException();

        Iterator <Entry<Time, Schedule>> it = railway.getScheduleIterator(stations.find(firstStationName.toUpperCase()));
        if(it == null) throw new NotTerminalStationException();

        return it;
    }

    public Iterator<Entry<String,Railway>> checkRailwaysOfStation(String stationName)
            throws StationDoesNotExistException {
        Station station = stations.find(stationName.toUpperCase());
        if(station == null) throw new StationDoesNotExistException();

        return stationsAndRailways.find(stationName.toUpperCase()).iterator();
    }

    public Iterator<Entry<Time, AVLTree<Integer, Time>>> checkTrainsOfStation(String stationName)
            throws StationDoesNotExistException{
        Station station = stations.find(stationName.toUpperCase());
        if(station == null) throw new StationDoesNotExistException();

        return station.getTrainsIterator();
    }

    public Schedule bestSchedule(String railwayName, String firstStationName, String finalStationName, Time time)
            throws RailwayDoesntExistException, StationNotInRailwayException, ImpossibleWayException{
        Railway railway = railways.find(railwayName.toUpperCase());
        if(railway == null) throw new RailwayDoesntExistException();

        return railway.getBestSchedule(stations.find(firstStationName.toUpperCase()),
                   stations.find(finalStationName.toUpperCase()), time);
    }

}
