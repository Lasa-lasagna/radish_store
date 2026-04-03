package com.radish.radish_store.service.impl;

import com.radish.radish_store.controller.dto.ProductItemDTO;
import com.radish.radish_store.repository.ProductRepository;
import com.radish.radish_store.repository.entity.ProductEntity;
import com.radish.radish_store.service.ProductService;
import com.radish.radish_store.service.mapper.ProductMapper;
import com.radish.radish_store.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    //ctrl+mayus+space
    @Override
    public List<ProductItemDTO> getList() {
        List<ProductEntity> entities = productRepository.findByActive(true);
        return entities.stream()
                .map(ProductMapper::fromEntityToDto).toList();
    }

    @Override
    public ProductItemDTO getItem(Long id) {
        return productRepository.findById(id)
                .map(
                        e->{
                            if (!e.getActive()){
                                return ProductMapper.voidDto();
                            }
                            return ProductMapper.fromEntityToDto(e);
                        }
                )
                .orElseThrow(()->new RuntimeException("Product with id " + id + " not found"));
    }

    @Override
    public void create(ProductItemDTO item) {
        ProductEntity entity = ProductMapper.fromDtoToEntity(item, new ProductEntity());
        entity.setActive(true);
        productRepository.save(entity);
    }

    @Override
    public void update(Long id, ProductItemDTO item) {
        Optional<ProductEntity> dbEntityOpt = productRepository.findById(id);
        if (dbEntityOpt.isEmpty()){
            throw new EntityNotFoundException("No entity with "+id+" is found to update");
        }
        if (Boolean.FALSE.equals(dbEntityOpt.get().getActive())){
            throw new EntityNotFoundException("Product "+id+" was previously eliminated");
        }

        //
        ProductEntity dbEntity = dbEntityOpt.get();
        ProductMapper.fromDtoToEntity(item, dbEntity);
        productRepository.save(dbEntity);
    }

    @Override
    public void deleteItem(Long id, boolean b) {
        Optional<ProductEntity> dbEntityOpt = productRepository.findByIdAndActive(id, b);
        if (dbEntityOpt.isEmpty()){
            throw new EntityNotFoundException("No entity with id "+id+" is found deleted");
        }
        ProductEntity dbEntity = dbEntityOpt.get();
        dbEntity.setActive(false);
        productRepository.save(dbEntity);
    }

    @Override
    public List<ProductItemDTO> findWithLetter(String a) {
        String find = a + "%";
        return productRepository.findByNameLike(find).stream().map(ProductMapper::fromEntityToDto).toList();
    }

}
