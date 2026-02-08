
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;
import Exceptions.*;
import dataStructures.*;

/**
 * Class that implements the Railway Interface, and supports the operations behind each Railway.
 */
public class RailwayClass implements Railway {

    /**
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     * Name of the Railway
     */
    String name;

    /**
     * List of the Stations of this Railway
     */
    List<Station> stations;

    /**
     * Dictionary Ordered by Time, of Schedules in way 1
     */
    OrderedDictionary<Time, Schedule> w1Trains;

    /**
     * Dictionary Ordered by Time, of Schedules in way 2 (reverse of way 1)
     */
    OrderedDictionary<Time, Schedule> w2Trains;

    /**
     * Constructor to the RailwayClass
     * @param name Railway's name
     * @pre name != null && stations.size() > 0
     */
    public RailwayClass(String name){
        this.name = name;
        w1Trains = new AVLTree<>();
        w2Trains = new AVLTree<>();
    }

    public String getName(){
        return name;
    }

    public Station[] getTerminalStations(){
        Station[] st = new Station[2];
        st[0] = stations.getFirst();
        st[1] = stations.getLast();
        return st;
    }

    public void setStations(List<Station> stations){
        this.stations = stations;
    }

    public boolean validScheduleToAdd(Schedule schedule) throws InvalidScheduleException {
        String ts1 = schedule.getInicialStation().getName();
        if( !(ts1.equals(stations.getFirst().getName()) || ts1.equals(stations.getLast().getName())))
            throw new InvalidScheduleException();
        validTimeOrder(schedule);
        validStationsOrder(schedule, ts1);
        noOvertaking(schedule);
        return true;
    }

    /**
     * Checks if the Time order of the schedule is correct, by throwing an exception if it is not.
     * @param schedule Schedule to add.
     * @throws InvalidScheduleException
     * @pre schedule != null
     */
    private void validTimeOrder(Schedule schedule) throws InvalidScheduleException {
        Iterator<Entry<Station, Time>> it = schedule.getSchedule();
        Entry<Station, Time> entry = it.next();
        while(it.hasNext()){
            Time timeOfLastStation = entry.getValue();
            entry = it.next();
            if(timeOfLastStation.compareTo(entry.getValue()) >= 0) throw new InvalidScheduleException();
        }
    }

    /**
     *  Counts the number of the stations in order if the counter isn't the same as the
     *  number of station on the schedule,means that not all the stations are in order
     *  if it's not in order throws the exception.
     * @param schedule Schedule to validate.
     * @param s1 The name of the first station of the given schedule.
     * @throws InvalidScheduleException
     * @pre schedule != null && s1 != null
     */
    private void validStationsOrder(Schedule schedule, String s1) throws InvalidScheduleException {
        Iterator<Entry<Station, Time>> it = schedule.getSchedule();
        Entry<Station, Time> entry = it.next();
        boolean way1 = s1.equals(stations.getFirst().getName());
        int counter = 0;
        if(way1){
            for(int i = 0; i < stations.size(); i++){         // if the train goes on the way "1" checks forward
                if (stations.get(i).equals(entry.getKey())) {
                    counter++;
                    if (counter == schedule.getNumOfStations()) break;
                    if(it.hasNext())entry = it.next();
                }
            }
        }else{
            for(int i = stations.size() - 1; i >= 0 ; i--){   // if the train goes on the way "2" checks backward
                if(stations.get(i).equals(entry.getKey())) {
                    counter++;
                    if(counter == schedule.getNumOfStations()) break;
                    if(it.hasNext())entry = it.next();
                }
            }
        }
        if(counter != schedule.getNumOfStations()) throw new InvalidScheduleException();
    }

    /**
     *  Analyzes the way in witch the train of the given Schedule goes and checks happens overtaking comparing
     *  with all w1Trains Schedules if way1 is true or with all w2Trains Schedules if way1 is false.
     *  To that calls "noOvertakingAnalyzer" if it returns false throws the exception.
     * @param schedule Schedule to validate.
     * @throws InvalidScheduleException
     * @pre schedule != null
     */
    private void noOvertaking(Schedule schedule) throws InvalidScheduleException{
        boolean way1 = schedule.getInicialStation().equals(stations.getFirst());
        if(way1){
            Iterator<Entry<Time, Schedule>> it = w1Trains.iterator();
            while(it.hasNext()) {
                Entry<Time, Schedule> entry = it.next();
                if(!noOvertakingAnalyzer(way1, entry.getValue(), schedule))throw new InvalidScheduleException();
            }
        }else{
            Iterator<Entry<Time, Schedule>> it = w2Trains.iterator();
            while(it.hasNext()) {
                Entry<Time, Schedule> entry = it.next();
                if(!noOvertakingAnalyzer(way1, entry.getValue(), schedule))throw new InvalidScheduleException();
            }
        }
    }


    /**
     * Analyzes if there is an overtaking happening between schedule1 and schedule2
     * returns true if an overtaking isn't happening and false if it is.
     * Explained:
     * 1) First compares the first station of witch to check if schedule2 should not be overtaken
     * or if it should nor overtake (witch changes how to compare);
     * 2) Then starts comparing all the similar stations seeing if it respects the comparison of the firsts Stations;
     * 3) To do so uses the method "stationBeforeStation" to now witch Iterator will advance to find the Station that
     * matches the station of the other iterator when the both entries have the same station it compares them.
     *
     * @param way1 true if going in "w1Trains", false true if going in "w2Trains".
     * @param schedule1 a Schedule of the Railway used to validate schedule2.
     * @param schedule2 the Schedule to be validated.
     * @return true if an overtaking isn't happening, false otherwise.
     * @pre way1 != null && schedule1 != null && schedule2 != null
     */
    private boolean noOvertakingAnalyzer(boolean way1, Schedule schedule1, Schedule schedule2){
        Iterator<Entry<Station, Time>> s1 = schedule1.getSchedule();
        Iterator<Entry<Station, Time>> s2 = schedule2.getSchedule();
        Entry<Station, Time> entry1 = s1.next();
        Entry<Station, Time> entry2 = s2.next();
        int beforeOrAfter = entry1.getValue().compareTo(entry2.getValue());
        if(beforeOrAfter < 0) { //entry1 before entry2
            while(s1.hasNext() || s2.hasNext() ) {
                Station stationOfs1 = entry1.getKey();
                Station stationOfs2 = entry2.getKey();
                if (s1.hasNext() && !stationOfs1.equals(stationOfs2) && stationBeforeStation(way1, stationOfs1, stationOfs2))
                    entry1 = s1.next();
                else if (s2.hasNext() && !stationOfs1.equals(stationOfs2) && stationBeforeStation(way1, stationOfs2, stationOfs1))
                    entry2 = s2.next();
                else{
                    if(stationOfs1.equals(stationOfs2) && entry1.getValue().compareTo(entry2.getValue()) >= 0) {
                        return false;
                    }else if(stationOfs1.equals(stationOfs2) && entry1.getValue().compareTo(entry2.getValue()) < 0) {
                        if(s1.hasNext()) entry1 = s1.next();
                        if(s2.hasNext()) entry2 = s2.next();
                    }
                    else return true;
                }
            }
            if(entry1.getKey().equals(entry2.getKey()) && entry1.getValue().compareTo(entry2.getValue()) >= 0)
                return false;
            return true;
        }else if(beforeOrAfter > 0){ // entry1 after entry2
            while(s1.hasNext() || s2.hasNext() ) {
                Station stationOfs1 = entry1.getKey();
                Station stationOfs2 = entry2.getKey();
                if (s1.hasNext() && !stationOfs1.equals(stationOfs2) && stationBeforeStation(way1, stationOfs1, stationOfs2))
                    entry1 = s1.next();
                else if (s2.hasNext() && !stationOfs1.equals(stationOfs2) && stationBeforeStation(way1, stationOfs2, stationOfs1))
                    entry2 = s2.next();
                else{
                    if(stationOfs1.equals(stationOfs2) && entry1.getValue().compareTo(entry2.getValue()) <= 0)
                        return false;
                    else if(stationOfs1.equals(stationOfs2) && entry1.getValue().compareTo(entry2.getValue()) > 0) {
                        if(s1.hasNext()) entry1 = s1.next();
                        if(s2.hasNext()) entry2 = s2.next();
                    }
                    else return true;
                }
            }
            if(entry1.getKey().equals(entry2.getKey()) && entry1.getValue().compareTo(entry2.getValue()) <= 0)
                return false;
            return true;
        }
        return false;
    }

    /**
     * Checks witch Station comes first, uses way1 to compare thinking in the right way and
     * returns true if s1 comes before than s2, false otherwise.
     * @param way1 true if train going in way 1, false otherwise.
     * @param s1 Station that supposedly comes first.
     * @param s2 Station that supposedly comes second.
     * @return true if s1 comes before than s2, false otherwise.
     * @pre way1 != null && s1 != null && s2 != null
     */
    private boolean stationBeforeStation(boolean way1, Station s1, Station s2){
        int pos1;
        int pos2;
        if(way1){
            pos1 = stations.find(s1);
            pos2 = stations.find(s2);
            return pos1 < pos2;
        }else{
            pos1 = stations.find(s1);
            pos2 = stations.find(s2);
            return pos1 > pos2;
        }
    }

    public void addSchedule(Schedule schedule){
        if(schedule.getInicialStation().equals(stations.getFirst()))
            w1Trains.insert(schedule.getInicialTime(), schedule);
        else
            w2Trains.insert(schedule.getInicialTime(), schedule);
    }

    public Schedule removeSchedule(Station firstStation, Time time)throws ScheduleDoesntExistException{
        if(firstStation.equals(stations.getFirst())){
            Schedule s = w1Trains.remove(time);
            if(s == null) throw new ScheduleDoesntExistException();
            return s;
        }else if(firstStation.equals(stations.getLast())){
            Schedule s = w2Trains.remove(time);
            if(s == null) throw new ScheduleDoesntExistException();
            return s;
        }else throw new ScheduleDoesntExistException();
    }

    public Iterator<Entry<Time,Schedule>> getScheduleIterator(Station initialStation){
        if(stations.getFirst().equals(initialStation))
            return w1Trains.iterator();
        else if(stations.getLast().equals(initialStation))
            return w2Trains.iterator();
        else return null;
    }


    /**
     * Gets the direction of the train, based on the initial and final stations.
     * returns positive if it goes on w1Trains and negative if it goes in w2Trains
     * @param firstStation initial station
     * @param finalStation final station
     * @return the difference between both final and initial stations position in the stations list
     * @pre firstStation != null && finalStation != null
     */
    private int getDirection(Station firstStation, Station finalStation){
        return stations.find(finalStation) - stations.find(firstStation);
    }

    /**
     * Handles 2 different exceptions relating to the method getBestSchedule, checking the existence of
     * 2 stations (initial and final) on the stations list.
     * @param a initial station
     * @param b final station
     * @throws StationNotInRailwayException
     * @throws ImpossibleWayException
     * @pre a != null && b != null
     */
    private void hasStations(Station a, Station b)throws StationNotInRailwayException, ImpossibleWayException{
        if(stations.find(a) == -1)
            throw new StationNotInRailwayException();
        else if(stations.find(b) == -1)
            throw new ImpossibleWayException();
    }

    public Schedule getBestSchedule(Station firstStation, Station finalStation, Time time)
            throws StationNotInRailwayException, ImpossibleWayException{
        OrderedDictionary<Time, Schedule> trains;
        Schedule sc;
        Schedule best = null;
        Time bestTime = null;
        Time arrivalTime;
        if(getDirection(firstStation, finalStation) > 0){trains = w1Trains;}
        else {trains = w2Trains;}
        Iterator<Entry<Time, Schedule>> it = trains.iterator();
        hasStations(firstStation, finalStation);
        while(it.hasNext()){
            sc = it.next().getValue();
            if(sc.hasStations(firstStation, finalStation)){
                arrivalTime = sc.getTimeOfStation(finalStation);
                if(bestTime == null && arrivalTime.compareTo(time) <= 0){
                    bestTime = arrivalTime;
                    best = sc;
                } else if (bestTime != null && arrivalTime.compareTo(bestTime) > 0 && arrivalTime.compareTo(time) <= 0){
                    bestTime = arrivalTime;
                    best = sc;
                }
            }
        }
        if(best == null) {
            throw new ImpossibleWayException();
        }
        return best;

    }



    public Iterator<Station> getStationsIterator(){return stations.iterator();}
}
