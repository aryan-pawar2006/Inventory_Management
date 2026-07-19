package com.aryan.enventry_mnagement.controller;


import com.aryan.enventry_mnagement.entity.Category;
import com.aryan.enventry_mnagement.entity.Product;
import com.aryan.enventry_mnagement.repository.Product_DataBase;
import com.aryan.enventry_mnagement.service.Inventory_Service;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/admin")
public class Admin {
    private Inventory_Service enventry;

    public Admin(Inventory_Service enventry) {
        this.enventry = enventry;
    }

    //this is  admin who will have some access of  following methods :
    @PutMapping
    public void addproduct(@RequestBody Product p1)
    {
        enventry.addproduct(p1);
    }
    @DeleteMapping("/remove/{id}")
    public void removeproduct(@PathVariable  int id)
    {
        enventry.deleteproduct(id);
    }
    @GetMapping("/search/{id}")
    public void searchproductbyid(@PathVariable int id)
    {
        for (Product p1: Product_DataBase.getlist().values())
        {
            if (p1.getId()==id)
            {
                Product_DataBase.getlist().remove(p1);
            }
        }
    }
    @GetMapping("/products")
    public Map<Integer,Product> getallproducts()
    {
        return enventry.getallproduct();
    }
   @PutMapping("/id/{id}/newstack/{stack}")
    public void updatestack(@PathVariable int id,@PathVariable double newstack)
    {

        for (Product p1: Product_DataBase.getlist().values())
        {
            if (p1.getId()==id)
            {
                p1.setVolume(newstack);
            }
        }
    }
    @PutMapping("/id/{id}/category/{category}")
    public void chagecategory(@PathVariable int id,@PathVariable Category category)
    {
        enventry.changecategoryofproduct(id,category);
    }
    @GetMapping("/name/{name}")
   public Product searchprdbyname(@PathVariable String name)
    {
        for (Product p1: Product_DataBase.getlist().values())
        {
            if (p1.getName().equals(name))
            {
                return enventry.searchproductbyid(p1.getId());
            }
        }
        return null;
    }
}
