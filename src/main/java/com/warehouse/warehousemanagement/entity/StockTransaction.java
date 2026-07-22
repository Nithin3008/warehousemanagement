package com.warehouse.warehousemanagement.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.warehouse.warehousemanagement.enums.TransactionTypes;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "stock_transaction")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class StockTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer quantity;

    private String note;

    @Enumerated(EnumType.STRING)
    private TransactionTypes transactionType;

    @ManyToOne
    @JoinColumn(name = "product_id")
    @JsonBackReference("product-stocktransactionlist")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    @JsonBackReference
    private Warehouse warehouse;

    @Column(nullable = true)
    private Long destinationWarehouseId;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
