package com.znaji.springdataspa.entity.embeded;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Entity
@Table(name = "orders")
public class Order {

    @EmbeddedId
    private OrderId id;
    private String orderDetails;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "city", column = @Column(name = "my_order_city")),
            @AttributeOverride(name = "street", column = @Column(name = "my_order_street"))
    })
    private Address address;
}
