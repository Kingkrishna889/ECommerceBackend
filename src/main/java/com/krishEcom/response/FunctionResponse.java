package com.krishEcom.response;

import com.krishEcom.dto.OrderHistory;
import com.krishEcom.model.Cart;
import com.krishEcom.model.Product;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FunctionResponse {
    private String functionName;
    private Cart userCart;
    private OrderHistory orderHistory;
    private Product product;
}
