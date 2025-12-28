package in.kishorbongu.foodiesapi.service;

import in.kishorbongu.foodiesapi.io.CartRequest;
import in.kishorbongu.foodiesapi.io.CartResponse;

public interface CartService {

    CartResponse addToCart(CartRequest request);

    CartResponse getCart();

    void clearCart();

    CartResponse removeFromCart(CartRequest cartRequest);
}
