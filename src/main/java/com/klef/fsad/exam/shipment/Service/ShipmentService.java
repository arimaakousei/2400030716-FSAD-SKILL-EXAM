package com.klef.fsad.exam.shipment.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.shipment.Model.Shipment;
import com.klef.fsad.exam.shipment.Repository.Repository;

@Service
public class ShipmentService
{
    @Autowired
    private Repository shipmentRepository;

    // Add Shipment
    public Shipment addShipment(Shipment shipment)
    {
        return shipmentRepository.save(shipment);
    }

    // Update Shipment
    public Shipment updateShipment(Shipment shipment)
    {
        return shipmentRepository.save(shipment);
    }
}