package com.ecommerce.productservice.Models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends BaseModel {

    private String tittle;
    private double price;
    private Category category;

}
