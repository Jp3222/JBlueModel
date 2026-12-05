package jsoftware.com.jblue.model.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;
import jsoftware.com.jblue.util.Func;
import jsoftware.com.jutil.db.JDBMapObject;

/**
 * DTO que gestiona la relación intermedia entre los procesos del sistema, los
 * usuarios del padrón y sus tomas de agua (Water Intake) correspondientes.
 *
 * @author Juan P. Campos C.
 * @since 2026-07-18
 * @version 1.0
 */
public class ProcessWaterIntakeUserDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int process_id;
    private int sequence;
    private int process_type;
    private int user_id;
    private int document_id;
    private int water_intake_user_id;
    private int payment_id;
    private int status;
    private int last_employee_update;
    private LocalDateTime date_update;
    private LocalDateTime date_register;
    private LocalDateTime date_end;

    public ProcessWaterIntakeUserDTO() {
        this.id = -1;
        this.process_id = -1;
        this.sequence = -1;
        this.process_type = -1;
        this.user_id = -1;
        this.document_id = -1;
        this.water_intake_user_id = -1;
        this.payment_id = -1;
        this.status = -1;
        this.last_employee_update = -1;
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

    public int getProcess_id() {
        return process_id;
    }

    public void setProcess_id(int process_id) {
        this.process_id = process_id;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getProcess_type() {
        return process_type;
    }

    public void setProcess_type(int process_type) {
        this.process_type = process_type;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getDocument_id() {
        return document_id;
    }

    public void setDocument_id(int document_id) {
        this.document_id = document_id;
    }

    public int getWater_intake_user_id() {
        return water_intake_user_id;
    }

    public void setWater_intake_user_id(int water_intake_user_id) {
        this.water_intake_user_id = water_intake_user_id;
    }

    public int getPayment_id() {
        return payment_id;
    }

    public void setPayment_id(int payment_id) {
        this.payment_id = payment_id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getLast_employee_update() {
        return last_employee_update;
    }

    public void setLast_employee_update(int last_employee_update) {
        this.last_employee_update = last_employee_update;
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
        hash = 59 * hash + this.id;
        hash = 59 * hash + this.sequence;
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
        final ProcessWaterIntakeUserDTO other = (ProcessWaterIntakeUserDTO) obj;
        if (this.id != other.id) {
            return false;
        }
        return this.sequence == other.sequence;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ProcessWaterIntakeUserDTO{");
        sb.append("id=").append(id);
        sb.append(", process_id=").append(process_id);
        sb.append(", sequence=").append(sequence);
        sb.append(", process_type=").append(process_type);
        sb.append(", user_id=").append(user_id);
        sb.append(", document_id=").append(document_id);
        sb.append(", water_intake_user_id=").append(water_intake_user_id);
        sb.append(", payment_id=").append(payment_id);
        sb.append(", status=").append(status);
        sb.append(", last_employee_update=").append(last_employee_update);
        sb.append(", date_update=").append(date_update);
        sb.append(", date_register=").append(date_register);
        sb.append(", date_end=").append(date_end);
        sb.append('}');
        return sb.toString();
    }

}
