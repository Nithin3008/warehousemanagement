package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.entity.Zone;
import com.warehouse.warehousemanagement.service.ZoneService;
import com.warehouse.warehousemanagement.service.impl.ZoneServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zone")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneServiceImpl zoneService;

    @GetMapping
    public ResponseEntity<List<Zone>>getAllZones(){
        List<Zone> allZone = zoneService.getAllZones();
        return ResponseEntity.ok(allZone);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Zone>getZoneById(@PathVariable Long id){
        Zone getZone = zoneService.getZoneById(id);
        return ResponseEntity.ok(getZone);
    }

    @PostMapping
    public ResponseEntity<Zone>createNewZone(@RequestBody Zone newZone){
        Zone createdZone = zoneService.createZone(newZone);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdZone);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Zone>updateZone(@PathVariable Long id, @RequestBody Zone updateZone){
        Zone updatedZone = zoneService.updateZone(id,updateZone);
        return ResponseEntity.ok(updatedZone);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteZone(@PathVariable Long id){
        zoneService.deleteZone(id);
        return  ResponseEntity.noContent().build();
    }
}
