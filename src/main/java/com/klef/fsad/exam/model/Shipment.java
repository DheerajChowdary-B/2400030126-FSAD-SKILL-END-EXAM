package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class Shipment 
{
    @Id
    private Integer shipmentId;   
    private String name;
    private Date shipmentDate;
    private String status;
    private String origin;
    private String destination;

  

    public Integer getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Integer shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getShipmentDate() {
        return shipmentDate;
    }

    public void setShipmentDate(Date shipmentDate) {
        this.shipmentDate = shipmentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
        
    }

	@Override
	public String toString() {
		return "Shipment [shipmentId=" + shipmentId + ", name=" + name + ", shipmentDate=" + shipmentDate + ", status="
				+ status + ", origin=" + origin + ", destination=" + destination + "]";
	}
}