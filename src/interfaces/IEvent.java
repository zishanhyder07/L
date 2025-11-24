package interfaces;

import java.time.*;
import java.util.*;

/**
 * IEvent Interface
 *
 * Represents a show or performance event spanning a date range.
 *
 * @author Charles C (chin134), L21
 *
 *
 * @version Nov 10 2025
 */

public interface IEvent {

    UUID getId();

    void setId(UUID id);

    String getName();

    void setName(String name);

    String getDescription();

    void setDescription(String description);

    LocalDate getDate();

    void setDate(LocalDate date);

    LocalTime getTime();
    void setTime(LocalTime time);
}
