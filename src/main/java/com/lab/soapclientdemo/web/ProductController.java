package com.lab.soapclientdemo.web;

import com.lab.soapclientdemo.soap.ProductSoapClient;
import com.lab.soapclientdemo.products.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductSoapClient productSoapClient;

    @GetMapping("/{id}")
    public Mono<Product> getProduct(@PathVariable long id) {
        return productSoapClient.getProduct(id);
    }

    @PostMapping
    public Mono<Product> addProduct(@RequestBody Product product) {
        // Note: The Product object here is the JAXB generated one.
        // In a real application, you might use a DTO and convert it.
        return productSoapClient.addProduct(product.getName(), product.getPrice());
    }
}
