package com.warehouse.warehousemanagement.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "warehouse_table")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Getter
@Setter
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String address;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "warehouse")//this tells go to warehouse_id in zones table
 @JsonManagedReference("warehouse-zones")
    private List<Zone> zones;

    @OneToMany(mappedBy = "warehouse")
    @JsonManagedReference("warehouse-stocklist")
    private List<Stock> stockList;

    @OneToMany(mappedBy = "warehouse")
    @JsonManagedReference("warehouse-stocktransaction")
    private List<StockTransaction> stockTransactionList;

}
//By including the mappedBy attribute in the warehouyse class, we mark it as the inverse side. this does not contain the fk and now zone is the owning side