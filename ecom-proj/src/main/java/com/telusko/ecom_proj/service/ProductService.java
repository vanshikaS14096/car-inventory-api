package com.telusko.ecom_proj.service;
import com.telusko.ecom_proj.Model.Product;
import com.telusko.ecom_proj.repo.ProductRepo;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@Service
@RestController
@NoArgsConstructor
@AllArgsConstructor

public class ProductService {
    @Autowired
    private ProductRepo repo;
    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id).get();
    }
}
