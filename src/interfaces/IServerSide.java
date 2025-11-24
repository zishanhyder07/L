package interfaces;

import models.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;
import java.util.UUID;
/**
 * Interface for administrative server-side management.
 *
 * @author zishanhyder
 *
 * @version November 10, 2025
 */
public interface IServerSide {

    void createShow(String name, LocalDate date, LocalTime time, UUID seatingChartId);

    void setSeatingArrangement(int showId, SeatingChart chart);

    void lockOutSection(int showId, String sectionId);

    void setVariablePricingRules(int showId, Map<String, Object> rules);


}
