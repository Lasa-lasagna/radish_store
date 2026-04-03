package com.radish.radish_store.controller;

import com.radish.radish_store.controller.dto.ProductItemDTO;
import com.radish.radish_store.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;


    @GetMapping
    public ResponseEntity<List<ProductItemDTO>> listProducts(){
        List<ProductItemDTO> items = productService.getList();
        return ResponseEntity.ok(items);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductItemDTO> getProduct(@PathVariable("id") Long id){
        ProductItemDTO item = productService.getItem(id);
        return ResponseEntity.ok(item);
    }

    @PostMapping
    public ResponseEntity<Void> createProduct(@RequestBody @Valid ProductItemDTO item){
        productService.create(item);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateProduct(@PathVariable("id") Long id, @RequestBody @Valid ProductItemDTO item){
        productService.update(id, item);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/id")
    public ResponseEntity<Void> deleteProduct(@PathVariable("id") Long id){
        productService.deleteItem(id,true);
        return ResponseEntity.ok().build();
    }

    @GetMapping("latte/{latte}")
    public ResponseEntity<List<ProductItemDTO>> listProductLatte(@PathVariable("latte") String latte){
        if (latte.isBlank()){
            return ResponseEntity.badRequest().build();
        }
        List<ProductItemDTO> listLatte = productService.findWithLetter(latte);
        return ResponseEntity.ok(listLatte);
    }
}
