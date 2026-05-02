package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

import java.util.Optional;

@Service
public class ShipmentService 
{
    @Autowired
    private ShipmentRepository shipmentRepository;

  
    public Shipment addShipment(Shipment shipment)
    {
       
        return shipmentRepository.save(shipment);
    }

  
    public Shipment updateShipment(Integer id, Shipment shipment)
    {
        Optional<Shipment> existing = shipmentRepository.findById(id);

        if(existing.isPresent())
        {
            Shipment s = existing.get();
            s.setName(shipment.getName());
            s.setShipmentDate(shipment.getShipmentDate());
            s.setStatus(shipment.getStatus());
            s.setOrigin(shipment.getOrigin());
            s.setDestination(shipment.getDestination());

            return shipmentRepository.save(s);
        }
        else
        {
            throw new RuntimeException("Shipment not found");
        }
    }
}