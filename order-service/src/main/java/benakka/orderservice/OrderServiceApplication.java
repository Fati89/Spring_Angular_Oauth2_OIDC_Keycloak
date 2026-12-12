package benakka.orderservice;

import benakka.orderservice.model.Product;
import benakka.orderservice.repository.OrderRepository;
import benakka.orderservice.repository.ProductItemRepository;
import benakka.orderservice.restClient.InventoryRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(
            OrderRepository orderRepository,
            ProductItemRepository productItemRepository,
            InventoryRestClient inventoryRestClient
    ){
        return args -> {
            List<Product> allProducts = inventoryRestClient.getAllProducts();
            allProducts.forEach(p->{
                System.out.println(p.getName());
            });
        };
    }
}
