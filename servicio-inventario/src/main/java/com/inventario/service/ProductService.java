package com.inventario.service;


import com.inventario.model.Product;

import java.util.List;

public interface ProductService {



        Product create(String nombre, Integer cantidad, Double precio);

        List<Product> findAll();

        Product findById(Long id);

        Product update(Long id, String nombre, Integer cantidad, Double precio);

        void delete(Long id);


}


