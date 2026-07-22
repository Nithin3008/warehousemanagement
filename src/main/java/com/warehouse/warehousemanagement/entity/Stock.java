package com.warehouse.warehousemanagement.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "stock_table")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "products_id")
    @JsonBackReference("product-stocklist")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "zone_id")
    @JsonBackReference("zone-stocklist")
    private Zone zone;

    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    @JsonBackReference("warehouse-stocklist")
    private Warehouse warehouse;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
