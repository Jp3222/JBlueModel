/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jblue.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import jsoftware.com.jblue.model.dto.WaterIntakeDTO;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;

/**
 *
 * @author juanp
 */
public class WaterIntakeDAO extends AbstractDAO implements ListComponentDAO<WaterIntakeDTO> {

    public WaterIntakeDAO(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    public boolean insert(JDBConnection connection, WaterIntakeDTO dto) throws SQLException {
        boolean res = false;
        String query = """
                           INSERT INTO wki_water_intakes
                           (sequence, sys_number, serial_number_fisical, observation, 
                            water_intake_type, address_id, location_description, 
                            status, last_employee_update)
                           VALUES(?,?,?,?,?,?,?,?,?)
                           """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, dto.getSequence());
            ps.setString(2, dto.getSys_number());
            ps.setString(3, dto.getSerial_number_fisical());
            ps.setString(4, dto.getObservation());
            ps.setInt(5, dto.getAddress_id());
            ps.setString(6, dto.getLocation_description());
            ps.setInt(7, dto.getStatus());
            ps.setInt(8, dto.getStatus());
            ps.setInt(9, dto.getLast_employee_update());
            res = ps.executeUpdate() > 0;
            if (!res) {
                throw new SQLException("INSERT CORRUPTO");
            }
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (!rs.next()) {
                    throw new SQLException("LLAVE NO GENERADA");
                }
                int generated_id = rs.getInt(1);
                res = generated_id > 0;
                if (!res) {
                    throw new SQLException("LLAVE GENERADA CORRUPTA");
                }
                dto.setId(generated_id);
            }
        } catch (SQLException ex) {
            throw ex;
        }
        return res;
    }

    public boolean updateStatus(JDBConnection connection, WaterIntakeDTO dto) throws Exception {
        boolean res = false;
        String query = """
                       UPDATE wki_water_intakes SET 
                            status = ?,
                            last_employee_update = ?
                       WHERE 
                            id = ?
                       """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, dto.getStatus());
            ps.setInt(2, dto.getLast_employee_update());
            ps.setInt(3, dto.getId());
            int rows_afected = ps.executeUpdate();
            res = rows_afected > 0;
            if (!res) {
                throw new SQLException("LA ACTUALIZACION AFECTO A %s REGISTROS".formatted(rows_afected));
            }
        } catch (SQLException e) {
            throw e;
        } catch (Exception e) {
            throw e;
        }
        return res;
    }

    @Override
    public List<WaterIntakeDTO> getList(JDBConnection connection) throws SQLException, Exception {
        List<WaterIntakeDTO> list = new ArrayList<>(15);
        String query = """
                   SELECT * FROM wki_water_intakes 
                   WHERE status = 1
                   """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int size = md.getColumnCount();
                String[] fields = new String[size];

                for (int i = 0; i < fields.length; i++) {
                    fields[i] = md.getColumnLabel(i + 1);
                }

                while (rs.next()) {
                    WaterIntakeDTO o = build(rs);
                    list.add(o);
                }

                // Validación estricta: Si la lógica de negocio exige resultados
                if (list.isEmpty()) {
                    // Opcional: puedes lanzar una excepción si "no encontrar nada" es un error
                    // throw new SQLException("LA CONSULTA NO DEVOLVIÓ REGISTROS");
                }
            }
        }
        return list;
    }

    public WaterIntakeDTO build(ResultSet rs) throws SQLException {
        WaterIntakeDTO dto = new WaterIntakeDTO();
        dto.setId(rs.getInt("id"));
        dto.setSequence(rs.getInt("id"));
        dto.setSys_number(rs.getString("id"));
        dto.setSerial_number_fisical(rs.getString("id"));
        dto.setObservation(rs.getString("id"));
        dto.setWater_intake_type(rs.getInt("id"));
        dto.setAddress_id(rs.getInt("id"));
        dto.setLocation_description(rs.getString("id"));
        dto.setStatus(rs.getInt("id"));
        dto.setLast_employee_update(rs.getInt("id"));
        Timestamp a = rs.getTimestamp("id");
        dto.setDate_update(a == null ? null : a.toLocalDateTime());

        Timestamp b = rs.getTimestamp("id");
        dto.setDate_register(b == null ? null : b.toLocalDateTime());

        Timestamp c = rs.getTimestamp("id");
        dto.setDate_end(c == null ? null : c.toLocalDateTime());
        return dto;
    }

}
