package jsoftware.com.jblue.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jsoftware.com.jblue.model.dto.StreetDTO;
import jsoftware.com.jblue.model.exp.DataAccesObjectException;
import jsoftware.com.jblue.model.exp.imp.CorruptInsertionException;
import jsoftware.com.jblue.model.exp.imp.KeyNotGenerateException;
import jsoftware.com.jblue.utils.FuncDAO;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;

/**
 * Data Access Object (DAO) para la gestión del catálogo de calles.
 * <br>
 * Implementa el mapeo dinámico por deltas y el control estricto de tipos de
 * datos.
 *
 * @author JUAN PABLO CAMPOS CASASANERO
 * @since 2026-05-31
 * @version 1.1
 */
public class StreetDAO extends AbstractDAO implements ListComponentDAO<StreetDTO> {

    private static final long serialVersionUID = 1L;

    public StreetDAO(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    /**
     * Recupera el catálogo general de calles activas en el sistema.
     * @param connection
     * @param o
     * @return 
     * @throws java.sql.SQLException
     */
    @Override
    public List<StreetDTO> getList(JDBConnection connection) throws SQLException {
        List<StreetDTO> list = new ArrayList<>(50);
        String query = "SELECT * FROM cat_street WHERE status = 1";

        try (PreparedStatement ps = connection.getNewPreparedStatement(query); ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData md = rs.getMetaData();
            int size = md.getColumnCount();
            String[] fields = new String[size];

            for (int i = 0; i < size; i++) {
                fields[i] = md.getColumnLabel(i + 1);
            }

            while (rs.next()) {
                StreetDTO dto = setStreet(rs);
                list.add(dto);
            }
        }
        return list;
    }

    /**
     * Inserta una nueva calle en el catálogo.
     * <p>
     * Realiza el casteo final a tipos numéricos para las relaciones foráneas de
     * MySQL y enriquece el DTO tras completarse la operación.
     * </p>
     */
    public boolean insert(JDBConnection connection, StreetDTO dto) throws SQLException, DataAccesObjectException {
        boolean res = false;
        String query = "INSERT INTO cat_street (street_name, colony_id, status, employee_last_update) VALUES (?, ?, 1, ?)";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, dto.getStreet_name());
            ps.setInt(2, dto.getColony_id());
            ps.setInt(3, dto.getStatus());
            ps.setInt(4, dto.getLast_employee_update());
            if (ps.executeUpdate() != PreparedStatement.EXECUTE_FAILED) {
                throw new CorruptInsertionException();
            }
            try (ResultSet gk = ps.getGeneratedKeys()) {
                if (!gk.next()) {
                    throw new KeyNotGenerateException();
                }
                int generated_id = gk.getInt(1);
                // Enriquecimiento del DTO alineado a las reglas de JBlue
                dto.setId(generated_id);
                res = true;
            }
        }
        return res;
    }

    /**
     * Realiza la baja lógica de la calle modificando su estado a inhabilitado.
     */
    public boolean delete(JDBConnection connection, StreetDTO dto) throws SQLException {
        String query = "UPDATE cat_street SET status = 3, date_end = CURRENT_TIMESTAMP WHERE id = ? AND status = 1";
        boolean res = false;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, dto.getId());
            int update_rows = ps.executeUpdate();
            res = update_rows != PreparedStatement.EXECUTE_FAILED && update_rows == 1;

            if (!res) {
                throw new SQLException("ELIMINACIÓN LÓGICA CORRUPTA: La calle con ID " + dto.getId() + " ya está inactiva o fue eliminada previamente.");
            }
        }
        return res;
    }

    public StreetDTO setStreet(ResultSet rs) throws SQLException {
        StreetDTO dto = new StreetDTO();
        dto.setId(rs.getInt("id"));
        dto.setStreet_name(rs.getString("street_name"));
        dto.setColony_id(rs.getInt("id"));
        dto.setStatus(rs.getInt("id"));
        dto.setLast_employee_update(rs.getInt("id"));
        dto.setDate_update(FuncDAO.getLocalDateTime(rs.getTimestamp("date_update")));
        dto.setDate_register(FuncDAO.getLocalDateTime(rs.getTimestamp("date_register")));
        dto.setDate_end(FuncDAO.getLocalDateTime(rs.getTimestamp("date_end")));
        return dto;
    }
}
