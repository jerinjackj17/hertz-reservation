package com.assignment3.hertzreservation.dao;

import com.assignment3.hertzreservation.domain.product.Product;
import java.util.List;

/*
 * DAO interface.
 * Service layer calls this .
 */
public interface ProductDtoService {

    List<Product> findProducts();
}
