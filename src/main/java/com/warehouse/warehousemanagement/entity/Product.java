package com.warehouse.warehousemanagement.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String sku;

    @Column(nullable = true)
    private String description;

    private Double price;

    private Integer quantity;

    private Integer minimumStockThreshold;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonBackReference("category-product")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier suppliers;

    @OneToMany(mappedBy = "product")
    @JsonManagedReference("product-stocklist")
    private List<Stock> stockList;

    @OneToMany(mappedBy = "product")
    @JsonManagedReference("product-stocktransactionlist")
    private List<StockTransaction> stockTransactionList;

    @OneToMany(mappedBy = "product")
    @JsonManagedReference("product-purchaseOrder")
    private List<PurchaseOrder> purchaseOrderList;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
//Products has relation Many2one relation with supplier this is uni direction relation becuase supplier don't need to know about the products, but products need to know his supplier
//Product says → "I belong to this Supplier" ✅
//Supplier doesn't say → "I have these Products" ❌ not needed

//Foreign key supplier_id lives in products table
//So products table owns the relationship
//Supplier table stays clean — no extra columns needed

//And due to this whenever we add a product to the db we need to give valid supplier
//@JsonManagedReference(value="product-purchaseOrder") we need to set value attribute to get rid of default Reference error. Only 1 jsonManaged, JsonBacked reference is allowed if we have multiple then we need to give value attribute