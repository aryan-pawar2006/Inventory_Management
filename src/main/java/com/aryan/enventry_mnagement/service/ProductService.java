package com.aryan.enventry_mnagement.service;

import com.aryan.enventry_mnagement.entity.Category;
import com.aryan.enventry_mnagement.entity.Product;
import com.aryan.enventry_mnagement.repository.Product_Repository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class Inventory_Service implements Inventory_Interface {
    @Override
    public Product addproduct(Product p1) {
        Product_Repository.getlist().put(p1.getId(), p1);
        return p1;
    }

    @Override
    public void deleteproduct(int id) {
        Product_Repository.getlist().remove(id);
    }

    @Override
    public Product searchproductbyid(int id) {
        for (Product p1 : Product_Repository.getlist().values()) {
            if (p1.getId() == id) {
                return p1;
            }
        }
        return null;
    }

    @Override
    public Map<Integer, Product> getallproduct() {
        return Product_Repository.getlist();
    }

    @Override
    public void allocatenewstacktoproduct(int id, double newvalue) {
        for (Product p1 : Product_Repository.getlist().values()) {
            if (p1.getId() == id) {
                p1.setVolume(newvalue);
            }
        }
    }

    @Override
    public Product searchproductbyname(String name) {
        for (Product p1 : Product_Repository.getlist().values()) {
            if (p1.getName().equals(name)) {
                return p1;
            }
        }
        return null;
    }

    @Override
    public void changecategoryofproduct(int id, Category category) {
        for (Product p1 : Product_Repository.getlist().values()) {
            if (p1.getId() == id) {
                p1.setCategory(category);
            }
        }
    }

}
