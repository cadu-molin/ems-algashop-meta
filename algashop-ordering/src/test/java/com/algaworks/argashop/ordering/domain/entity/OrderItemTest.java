package com.algaworks.argashop.ordering.domain.entity;

import com.algaworks.argashop.ordering.domain.valueobject.Money;
import com.algaworks.argashop.ordering.domain.valueobject.ProductName;
import com.algaworks.argashop.ordering.domain.valueobject.Quantity;
import com.algaworks.argashop.ordering.domain.valueobject.id.OrderId;
import com.algaworks.argashop.ordering.domain.valueobject.id.ProductId;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    @Test
    public void shouldGenerate() {
        OrderItem.brandNew()
                .productId(new ProductId())
                .quantity(new Quantity(1))
                .orderId(new OrderId())
                .productName(new ProductName("Mouse pad"))
                .price(new Money("100"))
                .build();
    }

}