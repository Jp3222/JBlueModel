package jsoftware.com.jblue.model.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO correspondiente al catálogo y registro de direcciones físicas de usuarios
 * (UsrAddress).
 * <br><br>
 * <strong>Estándar JBlue:</strong> Regula el transporte seguro de strings de
 * control, el mapeo condicional de propiedad y la nulidad defensiva en las
 * cadenas explicativas.
 *
 * @author JUAN PABLO CAMPOS CASASANERO
 * @since 2026-06-19
 * @version 1.1
 */
public class AddressDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int user_id;
    private int colony_id;
    private int street1_id;
    private int street2_id;
    private String inside_number;
    private String outside_number;
    private boolean is_owner;
    private String observation;
    private int employee_id;
    private int office_id;
    private int status;
    private LocalDateTime date_update;
    private LocalDateTime date_register;
    private LocalDateTime date_end;

    public AddressDTO() {
        this.id = -1;
        this.user_id = -1;
        this.colony_id = -1;
        this.street1_id = -1;
        this.street2_id = -1;
        this.inside_number = null;
        this.outside_number = null;
        this.is_owner = false;
        this.observation = null;
        this.employee_id = -1;
        this.office_id = -1;
        this.status = -1;
        this.date_update = null;
        this.date_register = null;
        this.date_end = null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getColony_id() {
        return colony_id;
    }

    public void setColony_id(int colony_id) {
        this.colony_id = colony_id;
    }

    public int getStreet1_id() {
        return street1_id;
    }

    public void setStreet1_id(int street1_id) {
        this.street1_id = street1_id;
    }

    public int getStreet2_id() {
        return street2_id;
    }

    public void setStreet2_id(int street2_id) {
        this.street2_id = street2_id;
    }

    public String getInside_number() {
        return inside_number;
    }

    public void setInside_number(String inside_number) {
        this.inside_number = inside_number;
    }

    public String getOutside_number() {
        return outside_number;
    }

    public void setOutside_number(String outside_number) {
        this.outside_number = outside_number;
    }

    public boolean isIs_owner() {
        return is_owner;
    }

    public void setIs_owner(boolean is_owner) {
        this.is_owner = is_owner;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public int getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }

    public int getOffice_id() {
        return office_id;
    }

    public void setOffice_id(int office_id) {
        this.office_id = office_id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getDate_update() {
        return date_update;
    }

    public void setDate_update(LocalDateTime date_update) {
        this.date_update = date_update;
    }

    public LocalDateTime getDate_register() {
        return date_register;
    }

    public void setDate_register(LocalDateTime date_register) {
        this.date_register = date_register;
    }

    public LocalDateTime getDate_end() {
        return date_end;
    }

    public void setDate_end(LocalDateTime date_end) {
        this.date_end = date_end;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + this.id;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final AddressDTO other = (AddressDTO) obj;
        return this.id == other.id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AddressDTO{");
        sb.append("id=").append(id);
        sb.append(", user_id=").append(user_id);
        sb.append(", colony_id=").append(colony_id);
        sb.append(", street1_id=").append(street1_id);
        sb.append(", street2_id=").append(street2_id);
        sb.append(", inside_number=").append(inside_number);
        sb.append(", outside_number=").append(outside_number);
        sb.append(", is_owner=").append(is_owner);
        sb.append(", observation=").append(observation);
        sb.append(", employee_id=").append(employee_id);
        sb.append(", office_id=").append(office_id);
        sb.append(", status=").append(status);
        sb.append(", date_update=").append(date_update);
        sb.append(", date_register=").append(date_register);
        sb.append(", date_end=").append(date_end);
        sb.append('}');
        return sb.toString();
    }

}
