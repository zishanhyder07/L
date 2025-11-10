package interfaces;

import java.time.*;
import java.util.*;

/**
 * IEvent Interface
 *
 * Represents a show or performance event spanning a date range.
 *
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface IEvent {

    UUID getId();

    void setId(UUID id);

    String getName();

    void setName(String name);

    String getDescription();

    void setDescription(String description);

    LocalDate getStartDate();

    void setStartDate(LocalDate startDate);

    LocalDate getEndDate();

    void setEndDate(LocalDate endDate);
}
