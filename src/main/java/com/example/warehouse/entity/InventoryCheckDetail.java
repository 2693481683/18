
package com.example.warehouse.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_check_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryCheckDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "check_id", nullable = false)
    private Long checkId;

    @Column(name = "goods_id", nullable = false)
    private Long goodsId;

    @Column(name = "goods_code", nullable = false, length = 50)
    private String goodsCode;

    @Column(name = "goods_name", nullable = false, length = 100)
    private String goodsName;

    @Column(name = "book_quantity", nullable = false)
    private Integer bookQuantity;

    @Column(name = "actual_quantity", nullable = false)
    private Integer actualQuantity;

    @Column(name = "diff_quantity")
    private Integer diffQuantity;

    @Column(length = 500)
    private String remark;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
