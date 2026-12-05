/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jblue.model.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Optional;
import javax.swing.DefaultComboBoxModel;
import jsoftware.com.jblue.model.dto.ProcessDTO;
import jsoftware.com.jblue.model.dto.UserTypeDTO;
import jsoftware.com.jblue.model.dto.vw.WaterIntakeUserPaymentDTO;
import jsoftware.com.jutil.db.JDBConnection;
import jsoftware.com.jutil.model.AbstractDAO;
import jsoftware.com.jutil.swingw.modelos.JTableModel;

/**
 *
 * @author juanp
 */
public class ViewsDAO extends AbstractDAO {

    private static final long serialVersionUID = 1L;

    public ViewsDAO(boolean flag_dev_log, String name_module) {
        super(flag_dev_log, name_module);
    }

    /**
     * Reconstruye y puebla un TableModel de forma dinámica basado en el tipo de
     * trámite.
     *
     * @param connection Conexión activa a la base de datos.
     * @param dto DTO con los filtros del proceso.
     * @return Instancia poblada de DefaultTableModel o JTableModel.
     * @throws SQLException Si ocurre un error en la consulta.
     */
    public JTableModel conceptPayment(JDBConnection connection, ProcessDTO dto) throws SQLException {
        String query = """
                    SELECT 
                        ID, CONCEPTO, MONEDA, MONTO, DESCUENTO, UNIDADES, TIPO_DE_UNIDAD, AÑO_FISCAL 
                    FROM 
                        vw_sys_payment_concept
                    WHERE 
                        TRAMITE = ?
                        AND AÑO_FISCAL = YEAR(CURRENT_DATE())
                   """;
        JTableModel model;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, dto.getProcess_type());

            // 1. Ejecutamos la consulta correctamente con executeQuery()
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int columnCount = md.getColumnCount();

                // 2. Extraemos los nombres/alias de las columnas
                String[] columnNames = new String[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    columnNames[i] = md.getColumnLabel(i + 1);
                }

                // 3. Inicializamos el modelo con los encabezados
                model = new JTableModel(columnNames, 0);

                // 4. Poblamos las filas mediante arreglos de objetos
                while (rs.next()) {
                    Object[] rowData = new Object[columnCount];
                    for (int i = 0; i < columnCount; i++) {
                        rowData[i] = rs.getObject(i + 1); // getObject preserva tipos nativos de SQL
                    }
                    model.addRow(rowData); // Agrega la fila de forma segura
                    System.out.println(Arrays.toString(rowData));
                }
            }
        }
        return model;
    }

    public DefaultComboBoxModel<UserTypeDTO> getUserType(JDBConnection connection, String process_type_id, DefaultComboBoxModel<UserTypeDTO> model) throws SQLException {
        model.removeAllElements();
        String query = """
                    SELECT 
                        ID_TIPO_USUARIO, TIPO_USUARIO
                    FROM 
                        vwc_user_type
                    WHERE 
                        ID_TRAMITE = ?
                   """;
        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setString(1, process_type_id);

            // 1. Ejecutamos la consulta correctamente con executeQuery()
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    UserTypeDTO o = new UserTypeDTO();
                    o.setId(rs.getInt("ID_TIPO_USUARIO"));
                    o.setDescription(rs.getString("TIPO_USUARIO"));
                    model.addElement(o);
                }
            }
        }
        return model;
    }

    public Optional<WaterIntakeUserPaymentDTO> get(JDBConnection connection, int id_toma) throws SQLException {
        String query = """
                    SELECT * FROM vww_wki_pym WHERE ID_TOMA = ? ORDER BY ULT_AÑO_PAGADO DESC;
                   """;

        try (PreparedStatement ps = connection.getNewPreparedStatement(query)) {
            ps.setInt(1, id_toma);
            // 1. Ejecutamos la consulta correctamente con executeQuery()
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                WaterIntakeUserPaymentDTO dto = new WaterIntakeUserPaymentDTO();
                dto.setId_toma(rs.getInt("ID_TOMA"));
                dto.setId_usuario(rs.getInt("ID_USUARIO"));
                dto.setNumero_toma(rs.getString("NUMERO_TOMA"));
                dto.setNombre_usuario(rs.getString("NOMBRE_USUARIO"));
                dto.setTipo_toma(rs.getString("TIPO_TOMA"));
                dto.setTipo_usuario(rs.getString("TIPO_USUARIO"));
                dto.setCuota(rs.getBigDecimal("CUOTA"));
                dto.setUlt_año_pago(rs.getInt("ULT_AÑO_PAGADO"));
                dto.setUlt_mes_pago(rs.getInt("ULT_MES_PAGADO"));
                dto.setMeses_pagados(rs.getInt("MESES_PAGADOS"));
                dto.setEne(rs.getBoolean("ENE"));
                dto.setFeb(rs.getBoolean("FEB"));
                dto.setMar(rs.getBoolean("MAR"));
                dto.setAbr(rs.getBoolean("ABR"));
                dto.setMay(rs.getBoolean("MAY"));
                dto.setJun(rs.getBoolean("JUN"));
                dto.setJul(rs.getBoolean("JUL"));
                dto.setAgo(rs.getBoolean("AGO"));
                dto.setSep(rs.getBoolean("SEP"));
                dto.setOct(rs.getBoolean("OCT"));
                dto.setNov(rs.getBoolean("NOV"));
                dto.setDic(rs.getBoolean("DIC"));
                dto.setStatus_pagos(rs.getInt("ESTATUS_PAGOS"));
                dto.setStatus_toma(rs.getInt("ESTATUS_TOMA"));
                dto.setStatus_usuario(rs.getInt("ESTATUS_USUARIO"));
                dto.setDate_register(rs.getTimestamp("date_register") != null ? rs.getTimestamp("date_register").toLocalDateTime() : null);
                return Optional.of(dto);
            }
        }
    }
}
