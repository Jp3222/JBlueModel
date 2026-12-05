/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jblue.model.dto;

import java.io.Serializable;

/**
 *
 * @author juanp
 */
public class UserTypeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String description;
    private String description_long;
    private int status;
    private int date_update;
    private int date_register;
    private int date_end;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription_long() {
        return description_long;
    }

    public void setDescription_long(String description_long) {
        this.description_long = description_long;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getDate_update() {
        return date_update;
    }

    public void setDate_update(int date_update) {
        this.date_update = date_update;
    }

    public int getDate_register() {
        return date_register;
    }

    public void setDate_register(int date_register) {
        this.date_register = date_register;
    }

    public int getDate_end() {
        return date_end;
    }

    public void setDate_end(int date_end) {
        this.date_end = date_end;
    }

    @Override
    public String toString() {
        return getDescription();
    }

}
