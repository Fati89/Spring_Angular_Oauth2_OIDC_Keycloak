package benakka.orderservice.entities;

import benakka.orderservice.enums.OrderState;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity @NoArgsConstructor @AllArgsConstructor @Getter @Setter @Builder @ToString
public class Orders {
    @Id
    private String id;
    private LocalDate date;
    @Enumerated(EnumType.STRING)
    private OrderState statel;
    @OneToMany(mappedBy = "order")
    private List<ProductItem> productItems;
}
