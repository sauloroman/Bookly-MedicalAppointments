package interfaces;

import java.util.ArrayList;

public interface modelDAO<T> {
    public ArrayList<T> getAll( int page, int limit );
    public boolean save(T data);
    public boolean changeStatus(int id, boolean status);
    public T getById( int id );
}
