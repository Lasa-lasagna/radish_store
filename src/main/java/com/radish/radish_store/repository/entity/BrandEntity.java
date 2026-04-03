package com.radish.radish_store.repository.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigInteger;
import java.util.List;

@Table(name="brand")
@Entity
@EntityListeners(AuditingEntityListener.class)
@Data
public class BrandEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="brand_id")
    private Integer id;

    @Column(name="brand_name")
    private String name;

    @OneToMany(mappedBy = "brandId")
    private List<ProductEntity> productEntityList;

}
