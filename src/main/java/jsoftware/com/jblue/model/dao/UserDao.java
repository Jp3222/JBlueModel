package jsoftware.com.jblue.model.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import jsoftware.com.jblue.model.dto.UserDTO;
import jsoftware.com.jblue.model.exp.imp.CorruptInsertionException;
import jsoftware.com.jblue.model.exp.imp.CorruptLogicDeleteException;
import jsoftware.com.jblue.model.exp.imp.CorruptUpdateException;
import jsoftware.com.jblue.model.exp.imp.KeyNotGenerateException;
import jsoftware.com.jblue.util.Func;
import jsoftware.com.jblue.utils.FuncDAO;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;
import jsoftware.com.jutil.swingw.modelos.JTableModel;

/**
 * Data Access Object para la gestión de usuarios generales de JBlue.
 *
 * @author JUAN PABLO CAMPOS CASASANERO
 * @version 2.0
 */
public class UserDao extends AbstractDAO implements TableComponentDAO<UserDTO>, ListComponentDAO<UserDTO> {

    private static final long serialVersionUID = 1L;

    private static final String BASE_COLUMNS
            = "id, rfc, curp, first_name, last_name1, last_name2, gender, birthdate, "
            + "email, phone_number1, phone_number2, user_type, office_id, "
            + "last_employee_update, status, date_update, date_register, date_end";

    public UserDao(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    /**
     * Registra un nuevo usuario en usr_user y enriquece el DTO con el ID
     * generado.
     */
    public int insert(JDBConnection connection, UserDTO user) throws SQLException, CorruptInsertionException, KeyNotGenerateException {
        int userId = 0;
        String query = """
                INSERT INTO usr_user (
                    rfc, curp, first_name, last_name1, last_name2,
                    gender, birthdate, email, phone_number1, phone_number2,
                    user_type, last_employee_update, office_id, status, date_register
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement ps = connection.getNewPreparedStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, user.getRfc());
            ps.setString(2, user.getCurp());
            ps.setString(3, user.getFirst_name());
            ps.setString(4, user.getLast_name1());
            setNull(ps, 5, user.getLast_name2());
            ps.setInt(6, user.getGender());
            setDateOrNull(ps, 7, user.getBirthdate());

            setNull(ps, 8, user.getEmail());
            setNull(ps, 9, user.getPhone_number1());
            setNull(ps, 10, user.getPhone_number2());

            ps.setInt(11, user.getUser_type());
            ps.setInt(12, user.getLast_employee_update());
            ps.setInt(13, user.getOffice_id());
            ps.setInt(14, user.getStatus());

            LocalDateTime registerDate = user.getDate_register() != null ? user.getDate_register() : LocalDateTime.now();
            ps.setTimestamp(15, Timestamp.valueOf(registerDate));

            int affectedRow = ps.executeUpdate();
            if (affectedRow == PreparedStatement.EXECUTE_FAILED || affectedRow != 1) {
                throw new CorruptInsertionException();
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new KeyNotGenerateException();
                }
                userId = rs.getInt(1);
                user.setId(userId);
                user.setDate_register(registerDate);
            }
        }
        return userId;
    }

    public boolean updateRfc(JDBConnection connection, UserDTO dto) throws SQLException, CorruptUpdateException {
        String query = """
                UPDATE usr_user SET
                    rfc = ?,
                    last_employee_update = ?,
                WHERE id = ? AND status NOT IN (3, 6)
                """;
        try (PreparedStatement pstmt = connection.getNewPreparedStatement(query)) {
            pstmt.setString(1, dto.getRfc());
            pstmt.setInt(2, dto.getLast_employee_update());
            pstmt.setInt(3, dto.getId());
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows != 1) {
                throw new CorruptUpdateException(
                        "EL MOVIMIENTO TRATO DE AFECTAR A: %s REGISTROS".formatted(affectedRows));
            }
            return true;
        }
    }

    public boolean updateCurp(JDBConnection connection, UserDTO dto) throws SQLException, CorruptUpdateException {
        String query = """
                UPDATE usr_user SET
                    curp = ?,
                    last_employee_update = ?,
                WHERE id = ? AND status NOT IN (3, 6)
                """;
        try (PreparedStatement pstmt = connection.getNewPreparedStatement(query)) {
            pstmt.setString(1, dto.getCurp());
            pstmt.setInt(2, dto.getLast_employee_update());
            pstmt.setInt(3, dto.getId());
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows != 1) {
                throw new CorruptUpdateException(
                        "EL MOVIMIENTO TRATO DE AFECTAR A: %s REGISTROS".formatted(affectedRows));
            }
            return true;
        }
    }

    public boolean updateName(JDBConnection connection, UserDTO dto) throws SQLException, CorruptUpdateException {
        String query = """
                UPDATE usr_user SET
                    first_name = ?, 
                    last_name1 = ?, 
                    last_name2 = ?,
                    last_employee_update = ?,
                WHERE id = ? AND status NOT IN (3, 6)
                """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setString(1, dto.getFirst_name());
            ps.setString(2, dto.getLast_name1());
            FuncDAO.setStringNull(ps, 3, dto.getLast_name2());
            ps.setInt(4, dto.getLast_employee_update());
            ps.setInt(5, dto.getId());
            int affectedRows = ps.executeUpdate();
            if (affectedRows != 1) {
                throw new CorruptUpdateException(
                        "EL MOVIMIENTO TRATO DE AFECTAR A: %s REGISTROS".formatted(affectedRows));
            }
            return true;
        }
    }

    public boolean updateInfoContact(JDBConnection connection, UserDTO dto) throws SQLException, CorruptUpdateException {
        String query = """
                UPDATE usr_user SET
                    email = ?, 
                    phone_number1 = ?, 
                    phone_number2 = ?,
                    last_employee_update = ?,
                WHERE id = ? AND status NOT IN (3, 6)
                """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setString(1, dto.getEmail());
            ps.setString(2, dto.getPhone_number1());
            FuncDAO.setStringNull(ps, 3, dto.getPhone_number2());
            ps.setInt(4, dto.getLast_employee_update());
            ps.setInt(5, dto.getId());
            int affectedRows = ps.executeUpdate();
            if (affectedRows != 1) {
                throw new CorruptUpdateException(
                        "EL MOVIMIENTO TRATO DE AFECTAR A: %s REGISTROS".formatted(affectedRows));
            }
            return true;
        }
    }

    public boolean updateBirthdate(JDBConnection connection, UserDTO dto) throws SQLException, CorruptUpdateException {
        String query = """
                UPDATE usr_user SET
                    birthdate = ?,
                    last_employee_update = ?,
                WHERE id = ? AND status NOT IN (3, 6)
                """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            FuncDAO.setDateNull(ps, 1, dto.getBirthdate());
            ps.setInt(2, dto.getLast_employee_update());
            ps.setInt(3, dto.getId());
            int affectedRows = ps.executeUpdate();
            if (affectedRows != 1) {
                throw new CorruptUpdateException(
                        "EL MOVIMIENTO TRATO DE AFECTAR A: %s REGISTROS".formatted(affectedRows));
            }
            return true;
        }
    }

    public boolean updateUserType(JDBConnection connection, UserDTO dto) throws SQLException, CorruptUpdateException {
        String query = """
                UPDATE usr_user SET
                    user_type = ?,
                    last_employee_update = ?,
                WHERE id = ? AND status NOT IN (3, 6)
                """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, dto.getUser_type());
            ps.setInt(2, dto.getLast_employee_update());
            ps.setInt(3, dto.getId());
            int affectedRows = ps.executeUpdate();
            if (affectedRows != 1) {
                throw new CorruptUpdateException(
                        "EL MOVIMIENTO TRATO DE AFECTAR A: %s REGISTROS".formatted(affectedRows));
            }
            return true;
        }
    }

    /**
     * Realiza una actualización selectiva (Delta Update) comparando DTO
     * anterior y nuevo.
     */
    public boolean updateUserDynamic(JDBConnection connection, UserDTO oldUser, UserDTO newUser) throws SQLException {
        List<String> setColumns = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();

        autoSet(oldUser.getRfc(), newUser.getRfc(), "rfc", setColumns, parameters);
        autoSet(oldUser.getCurp(), newUser.getCurp(), "curp", setColumns, parameters);
        autoSet(oldUser.getFirst_name(), newUser.getFirst_name(), "first_name", setColumns, parameters);
        autoSet(oldUser.getLast_name1(), newUser.getLast_name1(), "last_name1", setColumns, parameters);
        autoSet(oldUser.getLast_name2(), newUser.getLast_name2(), "last_name2", setColumns, parameters);
        autoSet(oldUser.getGender(), newUser.getGender(), "gender", setColumns, parameters);
        autoSet(oldUser.getBirthdate(), newUser.getBirthdate(), "birthdate", setColumns, parameters);
        autoSet(oldUser.getEmail(), newUser.getEmail(), "email", setColumns, parameters);
        autoSet(oldUser.getPhone_number1(), newUser.getPhone_number1(), "phone_number1", setColumns, parameters);
        autoSet(oldUser.getPhone_number2(), newUser.getPhone_number2(), "phone_number2", setColumns, parameters);
        autoSet(oldUser.getUser_type(), newUser.getUser_type(), "user_type", setColumns, parameters);
        autoSet(oldUser.getOffice_id(), newUser.getOffice_id(), "office_id", setColumns, parameters);
        autoSet(oldUser.getStatus(), newUser.getStatus(), "status", setColumns, parameters);

        if (setColumns.isEmpty()) {
            return true;
        }

        setColumns.add("last_employee_update");
        parameters.add(newUser.getLast_employee_update());

        String setClause = String.join(" = ?, ", setColumns) + " = ?";
        String dynamicUpdateSQL = "UPDATE usr_user SET " + setClause + " WHERE id = ? AND status = 1";

        try (PreparedStatement ps = connection.getNewPreparedStatement(dynamicUpdateSQL)) {
            int index = 1;
            for (Object param : parameters) {
                if (param == null) {
                    ps.setNull(index, Types.VARCHAR);
                } else if (param instanceof LocalDate localDate) {
                    ps.setDate(index, Date.valueOf(localDate));
                } else {
                    ps.setObject(index, param);
                }
                index++;
            }
            ps.setInt(index, oldUser.getId());
            return ps.executeUpdate() > 0;
        }
    }

    private <T> void autoSet(T oldValue, T newValue, String columnName, List<String> setColumns, List<Object> parameters) {
        if (!Objects.equals(oldValue, newValue)) {
            setColumns.add(columnName);
            parameters.add(newValue);
        }
    }

    /**
     * Baja lógica del usuario (status = 3) con validación estricta de 1 fila
     * afectada.
     */
    public boolean delete(JDBConnection connection, int userId, int employeeId) throws SQLException, CorruptLogicDeleteException {
        String query = """
                UPDATE usr_user SET
                    status = 3,
                    last_employee_update = ?,
                    date_end = CURRENT_TIMESTAMP
                WHERE id = ? AND status NOT IN (3, 6)
                """;
        try (PreparedStatement pstmt = connection.getNewPreparedStatement(query)) {
            pstmt.setInt(1, employeeId);
            pstmt.setInt(2, userId);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows != 1) {
                throw new CorruptLogicDeleteException(
                        "EL MOVIMIENTO TRATO DE AFECTAR A: %s REGISTROS".formatted(affectedRows));
            }
            return true;
        }
    }

    /**
     * Recupera un usuario por su ID mapeando las columnas tipadas del
     * ResultSet.
     */
    public Optional<UserDTO> findById(JDBConnection connection, int userId) throws SQLException {
        String query = "SELECT " + BASE_COLUMNS + " FROM usr_user WHERE id = ?";
        try (PreparedStatement pstmt = connection.getNewPreparedStatement(query)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    /**
     * Verifica la existencia de un usuario por ID, RFC, CURP o Nombre Completo.
     * Si existe, enriquece el DTO con id, status y office_id.
     */
    public boolean exists(JDBConnection connection, UserDTO dto) throws SQLException {
        if (dto.getId() > 0 && existsById(connection, dto)) {
            return true;
        }
        if (Func.isNotNullEmptyBlank(dto.getRfc()) && existsByRfc(connection, dto)) {
            return true;
        }
        if (Func.isNotNullEmptyBlank(dto.getCurp()) && existsByCurp(connection, dto)) {
            return true;
        }
        if (Func.isNotNullEmptyBlank(dto.getFirst_name())
                && Func.isNotNullEmptyBlank(dto.getLast_name1())
                && existsByName(connection, dto)) {
            return true;
        }
        return false;
    }

    private boolean existsById(JDBConnection connection, UserDTO dto) throws SQLException {
        String query = "SELECT id, status, office_id FROM usr_user WHERE id = ?";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, dto.getId());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    enrichIdentity(rs, dto);
                    return true;
                }
            }
        }
        return false;
    }

    public Optional<UserDTO> existsById(JDBConnection connection, int id) throws SQLException {
        String query = "SELECT id, status, office_id FROM usr_user WHERE id = ?";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    UserDTO mapRow = mapRow(rs);
                    return Optional.of(mapRow);
                }
            }
        }
        return Optional.empty();
    }

    private boolean existsByRfc(JDBConnection connection, UserDTO dto) throws SQLException {
        String query = "SELECT id, status, office_id FROM usr_user WHERE rfc = ?";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setString(1, dto.getRfc());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    enrichIdentity(rs, dto);
                    return true;
                }
            }
        }
        return false;
    }

    private boolean existsByCurp(JDBConnection connection, UserDTO dto) throws SQLException {
        String query = "SELECT id, status, office_id FROM usr_user WHERE curp = ?";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setString(1, dto.getCurp());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    enrichIdentity(rs, dto);
                    return true;
                }
            }
        }
        return false;
    }

    private boolean existsByName(JDBConnection connection, UserDTO dto) throws SQLException {
        boolean hasLastName2 = Func.isNotNullEmptyBlank(dto.getLast_name2());
        String query = hasLastName2
                ? "SELECT id, status, office_id FROM usr_user WHERE first_name = ? AND last_name1 = ? AND last_name2 = ?"
                : "SELECT id, status, office_id FROM usr_user WHERE first_name = ? AND last_name1 = ? AND last_name2 IS NULL";

        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setString(1, dto.getFirst_name());
            ps.setString(2, dto.getLast_name1());
            if (hasLastName2) {
                ps.setString(3, dto.getLast_name2());
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    enrichIdentity(rs, dto);
                    return true;
                }
            }
        }
        return false;
    }

    private void enrichIdentity(ResultSet rs, UserDTO dto) throws SQLException {
        dto.setId(rs.getInt("id"));
        dto.setStatus(rs.getInt("status"));
        dto.setOffice_id(rs.getInt("office_id"));
    }

    @Override
    public List<UserDTO> getList(JDBConnection connection, JTableModel model) {
        List<UserDTO> userList = new ArrayList<>();
        String query = "SELECT " + BASE_COLUMNS + " FROM usr_user";

        try (PreparedStatement pstmt = connection.getNewPreparedStatement(query); ResultSet rs = pstmt.executeQuery()) {
            if (model != null) {
                model.setRowCount(0);
            }
            while (rs.next()) {
                UserDTO user = mapRow(rs);
                userList.add(user);
                if (model != null) {
                    model.addRow(new Object[]{
                        user.getId(),
                        user.getFirst_name(),
                        user.getLast_name1(),
                        user.getLast_name2(),
                        user.getStatus(),
                        user.getDate_register()
                    });
                }
            }
        } catch (SQLException ex) {
            System.getLogger(this.getClass().getName())
                    .log(System.Logger.Level.ERROR, "Error en getList con modelo", ex);
        }
        return userList;
    }

    @Override
    public List<UserDTO> getList(JDBConnection connection) throws SQLException {
        List<UserDTO> list = new ArrayList<>(100);
        String query = "SELECT " + BASE_COLUMNS + " FROM usr_user WHERE status = 1";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public JTableModel buildModel(JDBConnection connection, JTableModel model) {
        getList(connection, model);
        return model;
    }

    /**
     * Carga en el DTO recibido los datos existentes en BD buscando por RFC
     * activo.
     */
    public boolean set(JDBConnection connection, UserDTO user) throws SQLException {
        String query = "SELECT " + BASE_COLUMNS + " FROM usr_user WHERE rfc = ? AND status = 1";
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setString(1, user.getRfc());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    copyInto(mapRow(rs), user);
                    return true;
                }
            }
        }
        return false;
    }

    private UserDTO mapRow(ResultSet rs) throws SQLException {
        UserDTO dto = new UserDTO();
        dto.setId(rs.getInt("id"));
        dto.setRfc(rs.getString("rfc"));
        dto.setCurp(rs.getString("curp"));
        dto.setFirst_name(rs.getString("first_name"));
        dto.setLast_name1(rs.getString("last_name1"));
        dto.setLast_name2(rs.getString("last_name2"));
        dto.setGender(rs.getInt("gender"));
        dto.setBirthdate(toLocalDate(rs.getDate("birthdate")));
        dto.setEmail(rs.getString("email"));
        dto.setPhone_number1(rs.getString("phone_number1"));
        dto.setPhone_number2(rs.getString("phone_number2"));
        dto.setUser_type(rs.getInt("user_type"));
        dto.setOffice_id(rs.getInt("office_id"));
        dto.setLast_employee_update(rs.getInt("last_employee_update"));
        dto.setStatus(rs.getInt("status"));
        dto.setDate_update(toLocalDateTime(rs.getTimestamp("date_update")));
        dto.setDate_register(toLocalDateTime(rs.getTimestamp("date_register")));
        dto.setDate_end(toLocalDateTime(rs.getTimestamp("date_end")));
        return dto;
    }

    private void copyInto(UserDTO source, UserDTO target) {
        target.setId(source.getId());
        target.setRfc(source.getRfc());
        target.setCurp(source.getCurp());
        target.setFirst_name(source.getFirst_name());
        target.setLast_name1(source.getLast_name1());
        target.setLast_name2(source.getLast_name2());
        target.setGender(source.getGender());
        target.setBirthdate(source.getBirthdate());
        target.setEmail(source.getEmail());
        target.setPhone_number1(source.getPhone_number1());
        target.setPhone_number2(source.getPhone_number2());
        target.setUser_type(source.getUser_type());
        target.setOffice_id(source.getOffice_id());
        target.setLast_employee_update(source.getLast_employee_update());
        target.setStatus(source.getStatus());
        target.setDate_update(source.getDate_update());
        target.setDate_register(source.getDate_register());
        target.setDate_end(source.getDate_end());
    }

    private void setDateOrNull(PreparedStatement pstmt, int index, LocalDate value) throws SQLException {
        if (value != null) {
            pstmt.setDate(index, Date.valueOf(value));
        } else {
            pstmt.setNull(index, Types.DATE);
        }
    }

    private LocalDate toLocalDate(Date date) {
        return date != null ? date.toLocalDate() : null;
    }

    private LocalDateTime toLocalDateTime(Timestamp timestamp) {
        return timestamp != null ? timestamp.toLocalDateTime() : null;
    }
}
