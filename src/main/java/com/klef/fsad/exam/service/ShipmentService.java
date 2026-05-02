package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository repo;

    public Shipment addShipment(Shipment shipment) {
        if (shipment.getShipmentId() == null) {
            throw new RuntimeException("Shipment ID must not be null");
        }
        return repo.save(shipment);
    }

    public Shipment updateShipment(Long id, Shipment shipment) {
        Shipment s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not Found"));

        s.setName(shipment.getName());
        s.setShipmentDate(shipment.getShipmentDate());
        s.setStatus(shipment.getStatus());
        s.setDestination(shipment.getDestination());

        return repo.save(s);
    }
}