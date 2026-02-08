
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

import App.*;
import Exceptions.*;
import dataStructures.*;
import java.io.*;
import java.util.Scanner;

/**
 * Main Class that establish the connection between the user and the program logic in the RailwayManagerClass.
 * Implements every input and output operation of the program.
 */
public class Main {
    private static final String MEMORY = "mem";

    //IL command outputs
    private static final String RAILWAY_INSERTED = "Inserção de linha com sucesso.";
    private static final String RAILWAY_ALREADY_EXISTS = "Linha existente.";

    //RL command outputs
    private static final String RAILWAY_REMOVED = "Remoção de linha com sucesso.";
    private static final String RAILWAY_DOESNT_EXIST = "Linha inexistente.";

    //IH command outputs
    private static final String SCHEDULE_INSERTED = "Criação de horário com sucesso.";
    private static final String INVALID_SCHEDULE = "Horário inválido.";

    //RH command outputs
    private static final String SCHEDULE_REMOVED = "Remoção de horário com sucesso.";
    private static final String SCHEDULE_DOESNT_EXIST= "Horário inexistente.";

    //CH command outputs
    private static final String NOT_INITIAL_STATION = "Estação de partida inexistente.";
    private static final String STATIONS_TIME_OUTPUT = "%s %02d:%02d\n";

    //MH command outputs
    private static final String IMPOSSIBLE_WAY = "Percurso impossível.";

    //CE command outputs
    private static final String STATION_DOESNT_EXIST = "Estação inexistente.";

    //LC command outputs
    private static final String TRAIN_AND_TIME = "Comboio %d %02d:%02d\n";

    //TA command output
    private static final String TA_MESSAGE = "Aplicação terminada.";

    /**
     * Enum that supports every Command code and description.
     */
    private enum Command {
        IL("IL", "Inserts a new Railway"),
        RL("RL", "Removes a Railway"),
        CL("CL", "Checks the Stations of a Railway"),
        IH("IH", "Inserts a new Schedule"),
        RH("RH", "Removes a Railway"),
        CH("CH", "Checks the Schedules of a Railway"),
        MH("MH", "Gives the best Time Line for the case"),
        CE("CE", "Checks the Railways of a Station"),
        LC("LC", "Checks the Schedules of a Station"),
        TA("TA", "Terminates the App"),
        UNKNOWN();

        private String commandInputName;
        private String description;

        /**
         * No paramater constructor to output the Unknown command.
         */
        Command() {
            this("", "");
        }

        /**
         * Constructor to the enum objects.
         * @param commandInputName Command's name.
         * @param description Command's description.
         */
        Command(String commandInputName, String description) {
            this.commandInputName = commandInputName;
            this.description = description;
        }
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        RailwayManager rm = load();
        Command command;
        do {
            command = getCommand(in);
            switch (command) {
                case IL -> insertRailway(in, rm);
                case RL -> removeRailway(in, rm);
                case CL -> checkStations(in, rm);
                case IH -> insertSchedule(in, rm);
                case RH -> removeSchedule(in, rm);
                case CH -> checkSchedulesOfRailway(in, rm);
                case MH -> bestSchedule(in, rm);
                case CE -> checkRailwaysOfStation(in, rm);
                case LC -> checkTrainsOfStation(in, rm);
                case TA -> System.out.println(TA_MESSAGE);
            }
        } while (!command.equals(Command.TA));
        store(rm);
        in.close();
    }

    /**
     * Method to get a Command
     * @param input Scanner
     * @return a command
     */
    private static Command getCommand(Scanner input) {
        String command = input.next().toUpperCase();
        return Command.valueOf(command);
    }

    /**
     * Stores the data of the program in a file
     * @param rm
     */
    private static void store(RailwayManager rm){
        try{
            ObjectOutputStream file = new ObjectOutputStream(
                    new FileOutputStream(MEMORY) );
            file.writeObject(rm);
            file.flush();
            file.close();
        }
        catch ( IOException e) {}
    }

    /**
     * Loads the data from the file and gets the program starting
     */
    private static RailwayManager load(){
        try{
            ObjectInputStream file = new ObjectInputStream(
                    new FileInputStream(MEMORY) );
            // Compiler gives a warning.
            RailwayManager rm = (RailwayManager) file.readObject();
            file.close();
            return rm;
        }
        catch (IOException | ClassNotFoundException e ) {return new RailwayManagerClass();}

    }


    /**
     * Method that supports the Command insertRailway, used to add a new Railway to the system.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void insertRailway(Scanner in, RailwayManager rm) {
        String railwayName = in.nextLine().trim();
        DoubleList<String> stations = new DoubleList<>();
        String s;
        while(!(s = in.nextLine().trim()).isEmpty()){
            stations.addLast(s);
        }
        try{
            rm.insertRailway(railwayName, stations);
            System.out.println(RAILWAY_INSERTED);
        }catch (AlreadyExistsException e) {
            System.out.println(RAILWAY_ALREADY_EXISTS);
        }
    }

    /**
     * Method that supports the Command removeRailway, used to remove a certain Railway from the system.
     * @param in Scanner
     * @param rm RailWayManager object
     * @pre in != null && rm != null
     */
    private static void removeRailway(Scanner in, RailwayManager rm) {
        String railwayName = in.nextLine().trim();
        try {
            rm.removeRailway(railwayName);
            System.out.println(RAILWAY_REMOVED);
        }catch(RailwayDoesntExistException e) {
            System.out.println(RAILWAY_DOESNT_EXIST);
        }
    }

    /**
     * Method that supports the Command checkStations, used to get every station of a Railway.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void checkStations(Scanner in, RailwayManager rm) {
        String railwayName = in.nextLine().trim();
        try {
            Iterator<Station> it =  rm.checkStations(railwayName);
            while(it.hasNext()) {
                System.out.println(it.next().getName());
            }
        }catch(RailwayDoesntExistException e) {
            System.out.println(RAILWAY_DOESNT_EXIST);
        }
    }

    /**
     * Method that supports the Command insertSchedule, used to add a new Schedule to an existent Railway.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void insertSchedule(Scanner in, RailwayManager rm) {
        String railwayName = in.nextLine().trim();
        int numOfTrain = in.nextInt();
        in.nextLine();
        List<String> stations = new DoubleList<>();

        List<Time> times = new DoubleList<>();
        String station_time;
        while((station_time = in.nextLine().trim()) != "") {
            int div = station_time.lastIndexOf(" ");
            stations.addLast(station_time.substring(0,div));
            String[] timeArr = station_time.substring(div+1).split(":", 2);
            Time t = new TimeClass(Integer.parseInt(timeArr[0]), Integer.parseInt(timeArr[1])); //h on 0 and m on 1
            times.addLast(t);
        }
        try{
            rm.insertSchedule(railwayName, numOfTrain, times, stations);
            System.out.println(SCHEDULE_INSERTED);
        }catch (InvalidScheduleException e) {
            System.out.println(INVALID_SCHEDULE);
        }catch (RailwayDoesntExistException e) {
            System.out.println(RAILWAY_DOESNT_EXIST);
        }
    }

    /**
     * Method that supports the Command removeSchedule, used to remove a Schedule from the system.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void removeSchedule(Scanner in, RailwayManager rm) {
        String railwayName = in.nextLine().trim();
        String station_time = in.nextLine().trim();
        int div = station_time.lastIndexOf(" ");
        String stationName = station_time.substring(0, div);
        String[] timeArr = station_time.substring(div+1).split(":", 2);
        Time t = new TimeClass(Integer.parseInt(timeArr[0]), Integer.parseInt(timeArr[1])); //h on 0 and m on 1
        try {
            rm.removeSchedule(railwayName, stationName, t);
            System.out.println(SCHEDULE_REMOVED);
        }catch (RailwayDoesntExistException e) {
            System.out.println(RAILWAY_DOESNT_EXIST);
        }catch (ScheduleDoesntExistException e){
            System.out.println(SCHEDULE_DOESNT_EXIST);
        }
    }

    /**
     * Method that supports the Command checkSchedules, used to get every Schedule that belongs to a specific
     * Railway and starts at a specific station.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void checkSchedulesOfRailway(Scanner in, RailwayManager rm) {
        String railwayName = in.nextLine().trim();
        String firstStationName = in.nextLine().trim();
        try{
            Iterator<Entry<Time, Schedule>> it = rm.checkSchedulesOfRailway(railwayName, firstStationName);
            while(it.hasNext()) {
                Entry<Time, Schedule> entry = it.next();
                Schedule s = entry.getValue();
                printSchedules(s);
            }
        }catch(RailwayDoesntExistException e){
            System.out.println(RAILWAY_DOESNT_EXIST);
        }catch(NotTerminalStationException e){
            System.out.println(NOT_INITIAL_STATION);
        }
    }

    /**
     * Auxiliary method to both checkSchedules and bestSchedule methods. Used to print Schedules using an Iterator.
     * @param s Schedule to print
     * @pre s != null
     */
    protected static void printSchedules(Schedule s){
        Iterator<Entry<Station, Time>> it = s.getSchedule();
        System.out.println(s.getNumOfTrain());
        while(it.hasNext()){
            Entry<Station, Time> entry2 = it.next();
            Time time = entry2.getValue();
            System.out.printf(STATIONS_TIME_OUTPUT,entry2.getKey().getName(), time.getHours(), time.getMinutes());
        }
    }

    /**
     * Method that supports the Command bestSchedule, used to get the best possible Schedule to travel from one to
     * another specific station, when also wanting to arrive to the final station before a certain time.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void bestSchedule(Scanner in, RailwayManager rm){
        String railwayName = in.nextLine().trim();
        String initialStation = in.nextLine().trim();
        String finalStation = in.nextLine().trim();
        String[] timeArr = in.nextLine().trim().split(":", 2);
        Time t = new TimeClass(Integer.parseInt(timeArr[0]), Integer.parseInt(timeArr[1]));
        try {
            Schedule s = rm.bestSchedule(railwayName, initialStation, finalStation, t);
            printSchedules(s);
        } catch (RailwayDoesntExistException e) {
            System.out.println(RAILWAY_DOESNT_EXIST);
        } catch (StationNotInRailwayException e){
            System.out.println(NOT_INITIAL_STATION);
        } catch (ImpossibleWayException e){
            System.out.println(IMPOSSIBLE_WAY);
        }
    }

    /**
     * Method that supports the Command checkRailwaysOfStation, used to get all
     * the Railways that pass through a specific station.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void checkRailwaysOfStation(Scanner in, RailwayManager rm){
        String stationName = in.nextLine().trim();
        try{
            Iterator<Entry<String,Railway>> it = rm.checkRailwaysOfStation(stationName);
            while(it.hasNext()) {
                Entry<String,Railway> entry = it.next();
                Railway r = entry.getValue();
                System.out.println(r.getName());
            }
        }catch (StationDoesNotExistException e){
            System.out.println(STATION_DOESNT_EXIST);
        }
    }

    /**
     * Method that supports the Command checkTrainsOfStation, used to get all
     * the Trains that pass through a specific station, and the Time they do.
     * @param in Scanner
     * @param rm RailwayManager object
     * @pre in != null && rm != null
     */
    private static void checkTrainsOfStation(Scanner in, RailwayManager rm){
        String stationName = in.nextLine().trim();
        try{
            Iterator<Entry<Time, AVLTree<Integer, Time>>> it = rm.checkTrainsOfStation(stationName);
            while(it.hasNext()) {
                Entry<Time,AVLTree<Integer, Time>> entry = it.next();
                Time time = entry.getKey();
                AVLTree<Integer, Time> t = entry.getValue();
                Iterator<Entry<Integer, Time>> it2 = t.iterator();
                while(it2.hasNext()) {
                    Entry<Integer, Time> entry2 = it2.next();
                    System.out.printf(TRAIN_AND_TIME, entry2.getKey(), time.getHours(), time.getMinutes());
                }

            }
        }catch (StationDoesNotExistException e){
            System.out.println(STATION_DOESNT_EXIST);
        }
    }
}


