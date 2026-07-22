package com.warehouse.warehousemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.stream.Stream;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WarehouseResponse {

    private Long id;

    private String name;

    private String city;

    private String address;
}
