package jsoftware.com.jblue.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import jsoftware.com.jblue.model.dto.AddressDTO;
import jsoftware.com.jblue.model.exp.imp.CorruptInsertionException;
import jsoftware.com.jblue.model.exp.imp.KeyNotGenerateException;
import jsoftware.com.jblue.utils.FuncDAO;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;

/**
 * DAO encargado de la persistencia e integridad de las direcciones de usuarios
 * del sistema.
 *
 * * @author JUAN PABLO CAMPOS CASASANERO
 * @since 2026-06-19
 * @version 1.1
 */
public class AddressDAO extends AbstractDAO {

    private static final long serialVersionUID = 1L;

    public AddressDAO(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    public boolean insert(JDBConnection connection, AddressDTO dto) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        boolean success = false;
        String query = "INSERT INTO usr_address ("
                + "user_id, colony_id, street1_id, street2_id, inside_number, outside_number, "
                + "is_owner, observation, employee_id, office_id, status"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, dto.getUser_id());
            ps.setInt(2, dto.getColony_id());
            ps.setInt(3, dto.getStreet1_id());
            FuncDAO.setIntNull(ps, 4, dto.getStreet2_id());
            FuncDAO.setStringNull(ps, 5, dto.getInside_number());
            FuncDAO.setStringNull(ps, 6, dto.getOutside_number());
            ps.setBoolean(7, dto.isIs_owner());
            ps.setString(8, dto.getObservation());
            ps.setInt(9, dto.getEmployee_id());
            ps.setInt(10, dto.getOffice_id());
            ps.setInt(11, dto.getStatus());
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected != 1) {
                throw new CorruptInsertionException();
            }
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    throw new KeyNotGenerateException();
                }
                success = true;
                dto.setId(rs.getInt("id"));
            }
        }
        return success;
    }

    /**
     * Valida la existencia previa de un domicilio idéntico basándose en
     * criterios únicos de ubicación (user_id, street1_id, street2_id e
     * inside_number).
     * <br><br>
     * <strong>Estándar JBlue (Enriquecimiento):</strong> Si el registro existe
     * en la base de datos, el método recupera los campos {@code id},
     * {@code status}, {@code office_id} y {@code date_register}, y los inyecta
     * directamente dentro del mapa del DTO recibido, permitiendo su uso
     * inmediato en la UI.
     *
     * @param connection Conexión activa y segura bajo la transacción actual.
     * @param dto DTO con los criterios de búsqueda que será enriquecido tras el
     * éxito de la operación.
     * @return {@code true} si el domicilio ya se encuentra registrado;
     * {@code false} en caso contrario.
     * @throws SQLException Si ocurre un error en la sintaxis o conexión del
     * motor (MySQL/SQLite).
     */
    public boolean exists(JDBConnection connection, AddressDTO dto) throws SQLException {
        boolean isRegistered = false;

        // Query optimizado que busca por los criterios clave y recupera los campos solicitados
        String query = "SELECT id, status, office_id, date_register "
                + "FROM usr_address "
                + "WHERE user_id = ? AND street1_id = ? AND inside_number = ? ";

        int street2Str = dto.getStreet2_id();
        boolean hasStreet2 = street2Str != -1;
        // Ajustamos dinámicamente el query para evaluar de forma correcta el estado NULL de la calle esquina
        if (hasStreet2) {
            query += "AND street2_id = ?";
        } else {
            query += "AND street2_id IS NULL";
        }
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            // 1. Inyección de parámetros base para el filtro
            ps.setInt(1, dto.getUser_id());
            ps.setInt(2, dto.getStreet1_id());
            ps.setString(3, dto.getInside_number());
            if (hasStreet2) {
                ps.setInt(4, street2Str);
            }
            // 2. Ejecución y lectura de datos
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    isRegistered = true;
                    // 3. ENRIQUECIMIENTO DEL DTO: Mapeo manual de campos recuperados hacia Strings
                    dto.setId(rs.getInt("id"));
                    dto.setStatus(rs.getInt("status"));
                    dto.setOffice_id(rs.getInt("office_id"));
                    Timestamp o = rs.getTimestamp("date_register");
                    dto.setDate_register(o == null ? null : o.toLocalDateTime());
                }
            }

        }
        return isRegistered;
    }
}
