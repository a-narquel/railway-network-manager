
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;

/**
 * Class that implements the Time Interface, and supports the operations behind each Time object.
 */
public class TimeClass implements Time {

    /**
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     * Hours and minutes
     */
    int hours, minutes;

    /**
     * Constructor to the TimeClass
     * @param hours hour number
     * @param minutes minute number
     * @pre hours != null && minutes != null
     */
    public TimeClass(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    public int getHours() { return hours; }

    public int getMinutes() { return minutes; }

    public int compareTo(Time other){
        int result = this.getHours() - other.getHours();
        if(result == 0)
            result = this.getMinutes() - other.getMinutes() ;
        return result;
    }
}
