package com.telusko.ecom_proj.Controller;

import com.telusko.ecom_proj.Model.Product;
import com.telusko.ecom_proj.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin
@Controller
@RestController
@RequestMapping("/api/")
public class ProductController {
    @Autowired
    private ProductService service;
    public String greet(){
        return "hello world";
    }
    @GetMapping("products")
    public List<Product> getProducts(){
        return service.getProducts();
    }
    @GetMapping("products/{id}")
    public Product getProductById(@PathVariable int id){
        return service.getProductById(id);
    }
}
