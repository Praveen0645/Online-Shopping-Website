package Global.shopping.com.onlineshop.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import Global.shopping.com.onlineshop.model.CartItem;
import Global.shopping.com.onlineshop.model.Product;
import jakarta.servlet.http.HttpSession;

@Service
public class CartService {

    private static final String CART_SESSION_KEY = "cartItems";

    @SuppressWarnings("unchecked")
    public List<CartItem> getCart(HttpSession session) {
        Object existing = session.getAttribute(CART_SESSION_KEY);
        if (existing instanceof List<?> list) {
            return (List<CartItem>) list;
        }

        List<CartItem> cart = new ArrayList<>();
        session.setAttribute(CART_SESSION_KEY, cart);
        return cart;
    }

    public void addProduct(HttpSession session, Product product) {
        List<CartItem> cart = getCart(session);
        for (CartItem item : cart) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }

        cart.add(new CartItem(product, 1));
    }

    public void updateQuantity(HttpSession session, Long productId, int quantity) {
        List<CartItem> cart = getCart(session);
        cart.removeIf(item -> item.getProduct().getId().equals(productId) && quantity <= 0);
        for (CartItem item : cart) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(quantity);
                return;
            }
        }
    }

    public void removeProduct(HttpSession session, Long productId) {
        List<CartItem> cart = getCart(session);
        cart.removeIf(item -> item.getProduct().getId().equals(productId));
    }

    public void clearCart(HttpSession session) {
        session.setAttribute(CART_SESSION_KEY, new ArrayList<CartItem>());
    }

    public int cartSize(HttpSession session) {
        return getCart(session).stream().mapToInt(CartItem::getQuantity).sum();
    }

    public double cartTotal(HttpSession session) {
        return getCart(session).stream().mapToDouble(CartItem::getTotal).sum();
    }
}
