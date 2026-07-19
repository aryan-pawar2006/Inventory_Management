package com.aryan.enventry_mnagement.service;

import com.aryan.enventry_mnagement.entity.Category;
import com.aryan.enventry_mnagement.entity.Product;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public interface Inventory_Interface {
    //create the different methods that we gone be used in this project :
    public Product addproduct(Product p1);

    public void deleteproduct(int id);

    public Product searchproductbyid(int id);

    public Map<Integer, Product> getallproduct();

    public void allocatenewstacktoproduct(int id, double newvalue);

    public Product searchproductbyname(String name);

    public void changecategoryofproduct(int id, Category category);
}
