/*
 * Copyright (C) 2025 juanp
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package jsoftware.com.jblue.model.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 *
 * @author juanp
 */
public class WaterIntakeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int sequence;
    private String sys_number;
    private String serial_number_fisical;
    private String observation;
    private int water_intake_type;
    private int address_id;
    private String location_description;
    private int status;
    private int last_employee_update;
    private LocalDateTime date_update;
    private LocalDateTime date_register;
    private LocalDateTime date_end;

    public WaterIntakeDTO() {
        this.id = -1;
        this.sequence = -1;
        this.sys_number = null;
        this.serial_number_fisical = null;
        this.observation = null;
        this.water_intake_type = -1;
        this.address_id = -1;
        this.location_description = null;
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

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getSys_number() {
        return sys_number;
    }

    public void setSys_number(String sys_number) {
        this.sys_number = sys_number;
    }

    public String getSerial_number_fisical() {
        return serial_number_fisical;
    }

    public void setSerial_number_fisical(String serial_number_fisical) {
        this.serial_number_fisical = serial_number_fisical;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public int getWater_intake_type() {
        return water_intake_type;
    }

    public void setWater_intake_type(int water_intake_type) {
        this.water_intake_type = water_intake_type;
    }

    public int getAddress_id() {
        return address_id;
    }

    public void setAddress_id(int address_id) {
        this.address_id = address_id;
    }

    public String getLocation_description() {
        return location_description;
    }

    public void setLocation_description(String location_description) {
        this.location_description = location_description;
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
        hash = 89 * hash + this.id;
        hash = 89 * hash + this.sequence;
        hash = 89 * hash + Objects.hashCode(this.sys_number);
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
        final WaterIntakeDTO other = (WaterIntakeDTO) obj;
        if (this.id != other.id) {
            return false;
        }
        if (this.sequence != other.sequence) {
            return false;
        }
        return Objects.equals(this.sys_number, other.sys_number);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("WaterIntakeDTO{");
        sb.append("id=").append(id);
        sb.append(", sequence=").append(sequence);
        sb.append(", sys_number=").append(sys_number);
        sb.append(", serial_number_fisical=").append(serial_number_fisical);
        sb.append(", observation=").append(observation);
        sb.append(", water_intake_type=").append(water_intake_type);
        sb.append(", address_id=").append(address_id);
        sb.append(", location_description=").append(location_description);
        sb.append(", status=").append(status);
        sb.append(", last_employee_update=").append(last_employee_update);
        sb.append(", date_update=").append(date_update);
        sb.append(", date_register=").append(date_register);
        sb.append(", date_end=").append(date_end);
        sb.append('}');
        return sb.toString();
    }

}
