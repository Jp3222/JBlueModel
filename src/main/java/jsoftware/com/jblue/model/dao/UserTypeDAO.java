package jsoftware.com.jblue.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jsoftware.com.jblue.model.dto.UserTypeDTO;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;

/**
 * DAO para la consulta de tipos de usuario (usr_user_type).
 *
 * @author juanp
 */
public class UserTypeDAO extends AbstractDAO implements ListComponentDAO<UserTypeDTO> {

    private static final long serialVersionUID = 1L;

    private static final String BASE_COLUMNS
            = "id, description, description_long, status, date_update, date_register, date_end";

    public UserTypeDAO(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    @Override
    public List<UserTypeDTO> getList(JDBConnection connection) throws SQLException {
        List<UserTypeDTO> list = new ArrayList<>(10);
        String query = "SELECT " + BASE_COLUMNS + " FROM usr_user_type WHERE status = 1";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    private UserTypeDTO mapRow(ResultSet rs) throws SQLException {
        UserTypeDTO dto = new UserTypeDTO();
        dto.setId(rs.getInt("id"));
        dto.setDescription(rs.getString("description"));
        dto.setDescription_long(rs.getString("description_long"));
        dto.setStatus(rs.getInt("status"));
        dto.setDate_update(rs.getInt("date_update"));
        dto.setDate_register(rs.getInt("date_register"));
        dto.setDate_end(rs.getInt("date_end"));
        return dto;
    }
}
