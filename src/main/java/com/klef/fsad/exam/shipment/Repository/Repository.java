package com.klef.fsad.exam.shipment.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.shipment.Model.Shipment;

public interface Repository extends JpaRepository<Shipment, Integer>
{

}