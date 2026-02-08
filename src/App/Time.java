
/*
 * @author André Narquel (67870) a.narquel@campus.fct.unl.pt
 * @author Tomás Silva (68725) tmo.silva@campus.fct.unl.pt
 */

package App;
import java.io.Serializable;

/**
 * Interface that supports the TimeClass Class.
 */
public interface Time extends Comparable<Time>, Serializable {

    /**
     * Returns the Hour number.
     * @return Hour number
     */
    int getHours();

    /**
     * Returns the Minute number
     * @return Minute number
     */
    int getMinutes();
}
