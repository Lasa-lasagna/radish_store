package com.radish.radish_store.repository.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "productos")
@Data
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="product_id")
    private long id;

    @Column(name="nombre")
    private String name;

    @Column(name="descripcion")
    private String description;

    @Column(name="precio")
    private BigDecimal price;

    @Column(name="stock")
    private Integer stock;

    @Column(name="activo")
    private Boolean active;

    @CreatedDate
    @Column(name="fecha_creacion", updatable = false)
    private LocalDateTime creationDate;

    @LastModifiedDate
    @Column(name="fecha_actualizacion", insertable = false)
    private LocalDateTime updateDate;
//
//    @ManyToOne
//    @JoinColumn(name = "brand_id")
    private Long brandId;
}