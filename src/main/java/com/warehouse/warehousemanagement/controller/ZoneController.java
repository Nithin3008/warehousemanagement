package com.warehouse.warehousemanagement.controller;

import com.warehouse.warehousemanagement.dto.ZoneRequest;
import com.warehouse.warehousemanagement.dto.ZoneResponse;
import com.warehouse.warehousemanagement.entity.Zone;
import com.warehouse.warehousemanagement.service.ZoneService;
import com.warehouse.warehousemanagement.service.impl.ZoneServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zone")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneServiceImpl zoneService;

    @GetMapping
    public ResponseEntity<List<ZoneResponse>>getAllZones(){
        List<ZoneResponse> allZone = zoneService.getAllZones();
        return ResponseEntity.ok(allZone);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZoneResponse>getZoneById(@PathVariable Long id){
        ZoneResponse getZone = zoneService.getZoneById(id);
        return ResponseEntity.ok(getZone);
    }

    @PostMapping
    public ResponseEntity<ZoneResponse>createNewZone(@Valid @RequestBody ZoneRequest newZone){
        ZoneResponse createdZone = zoneService.createZone(newZone);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdZone);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ZoneResponse>updateZone(@PathVariable Long id, @Valid  @RequestBody ZoneRequest updateZone){
        ZoneResponse updatedZone = zoneService.updateZone(id,updateZone);
        return ResponseEntity.ok(updatedZone);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteZone(@PathVariable Long id){
        zoneService.deleteZone(id);
        return  ResponseEntity.noContent().build();
    }
}
