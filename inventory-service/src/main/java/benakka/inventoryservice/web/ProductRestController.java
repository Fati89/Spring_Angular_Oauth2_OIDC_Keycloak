package benakka.inventoryservice.web;

import benakka.inventoryservice.entities.Product;
import benakka.inventoryservice.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
@CrossOrigin("*")
public class ProductRestController {
    private ProductRepository productRepository;

    @GetMapping("/products")
    //@PreAuthorize("hasAuthority('ADMIN')")
    public List<Product> productList(){
        return productRepository.findAll();
    }


    @GetMapping("/products/{id}")
    //@PreAuthorize("hasAuthority('USER')")
    public Product productList(@PathVariable String id){
        return productRepository.findById(id).orElse(null);
    }

//    @GetMapping("/auth")
//    public Authentication authentication(Authentication authentication){
//        return authentication;
//    }


}