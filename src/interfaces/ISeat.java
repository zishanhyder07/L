package interfaces;

/**
 * ISeat Interface
 * 
 * Interface defining seat information and operations for managing
 * individual seats in a seating chart.
 *
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */
public interface ISeat {
    String getId();

    void setId(String id);

    String getLabel();

    void setLabel(String label);

    String getCategory();

    void setCategory(String category);

    int getRow();

    void setRow(int row);

    int getCol();

    void setCol(int col);

    String getStatus();

    void setStatus(String status);
}
