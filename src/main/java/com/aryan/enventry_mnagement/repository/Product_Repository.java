package com.aryan.enventry_mnagement.repository;

import com.aryan.enventry_mnagement.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Repository
public class Product_DataBase {
    private static Map<Integer, Product> productList=new HashMap<>();

    public static Map<Integer,Product> getlist()
    {
        return productList;
    }
}
