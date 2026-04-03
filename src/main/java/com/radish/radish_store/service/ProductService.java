package com.radish.radish_store.service;

import com.radish.radish_store.controller.dto.ProductItemDTO;

import java.util.List;

public interface ProductService {

    List<ProductItemDTO> getList();

    ProductItemDTO getItem(Long id);

    void create(ProductItemDTO item);

    void update(Long id, ProductItemDTO item);

    void deleteItem(Long id,boolean b);

    List<ProductItemDTO> findWithLetter(String a);
}
