package com.example.app.model;

import javax.persistence.*;

@Entity
@Table(name = "machine")
public class Machine {

    @Id
    private String id;

    private String name;
    private String plant;
    private String model;
    private String capacity;
    private Integer commissionYear;
    private String serialNo;

    public Machine() {}

    public Machine(String id, String name, String plant, String model, String capacity, Integer commissionYear, String serialNo) {
        this.id = id;
        this.name = name;
        this.plant = plant;
        this.model = model;
        this.capacity = capacity;
        this.commissionYear = commissionYear;
        this.serialNo = serialNo;
    }

    // getters/setters...
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPlant() { return plant; }
    public void setPlant(String plant) { this.plant = plant; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getCapacity() { return capacity; }
    public void setCapacity(String capacity) { this.capacity = capacity; }
    public Integer getCommissionYear() { return commissionYear; }
    public void setCommissionYear(Integer commissionYear) { this.commissionYear = commissionYear; }
    public String getSerialNo() { return serialNo; }
    public void setSerialNo(String serialNo) { this.serialNo = serialNo; }
}