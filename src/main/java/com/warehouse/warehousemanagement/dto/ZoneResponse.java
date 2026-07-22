package com.warehouse.warehousemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ZoneResponse {

    private Long zoneId;

    private String name;

    private Long warehouseId;

    private String warehouseName;
}
