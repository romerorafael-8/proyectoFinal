package com.inventario.service;

import com.inventario.model.Product;
import com.inventario.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {



    private final ProductRepository productRepository;

    @Override
    public Product create(String nombre, Integer cantidad, Double precio) {
        Product product = Product.builder()
                .nombre(nombre)
                .cantidad(cantidad)
                .precio(precio)
                .build();

        return productRepository.save(product);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado con id " + id));
    }

    @Override
    public Product update(Long id, String nombre, Integer cantidad, Double precio) {
        Product existing = findById(id);

        existing.setNombre(nombre);
        existing.setCantidad(cantidad);
        existing.setPrecio(precio);

        return productRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Product existing = findById(id);
        productRepository.delete(existing);
    }
}
