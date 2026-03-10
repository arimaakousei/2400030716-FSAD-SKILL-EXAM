package com.klef.fsad.exam.shipment.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.shipment.Model.Shipment;
import com.klef.fsad.exam.shipment.Service.ShipmentService;

@RestController
@RequestMapping("/shipment")
public class ShipmentController
{
    @Autowired
    private ShipmentService shipmentService;

    // POST - Add Shipment
    @PostMapping("/add")
    public Shipment addShipment(@RequestBody Shipment shipment)
    {
        return shipmentService.addShipment(shipment);
    }

    // PUT - Update Shipment
    @PutMapping("/update")
    public Shipment updateShipment(@RequestBody Shipment shipment)
    {
        return shipmentService.updateShipment(shipment);
    }
}