package DataAccess;

import java.sql.SQLException;
import java.util.List;

public interface IDAO<T> {
    List<T> readAll()                    throws SQLException;
    boolean create (T entity)            throws SQLException;
    boolean update (T entity)            throws SQLException;
    boolean delete (Integer id)          throws SQLException;
}
