package com.lab.soapclientdemo.soap;

import com.lab.soapclientdemo.products.AddProductRequest;
import com.lab.soapclientdemo.products.AddProductResponse;
import com.lab.soapclientdemo.products.GetProductRequest;
import com.lab.soapclientdemo.products.GetProductResponse;
import com.lab.soapclientdemo.products.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductSoapClient {

    private final WebServiceTemplate webServiceTemplate;

    public Mono<Product> getProduct(long id) {
        GetProductRequest request = new GetProductRequest();
        request.setId(id);

        return Mono.fromCallable(() -> (GetProductResponse) webServiceTemplate.marshalSendAndReceive(request))
                .map(GetProductResponse::getProduct);
    }

    public Mono<Product> addProduct(String name, double price) {
        AddProductRequest request = new AddProductRequest();
        request.setName(name);
        request.setPrice(price);

        return Mono.fromCallable(() -> (AddProductResponse) webServiceTemplate.marshalSendAndReceive(request))
                .map(AddProductResponse::getProduct);
    }
}
