package Global.shopping.com.onlineshop.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import Global.shopping.com.onlineshop.model.CartItem;
import Global.shopping.com.onlineshop.model.Order;
import Global.shopping.com.onlineshop.model.Product;
import Global.shopping.com.onlineshop.model.User;
import Global.shopping.com.onlineshop.service.CartService;
import Global.shopping.com.onlineshop.service.OrderService;
import Global.shopping.com.onlineshop.service.ProductService;
import Global.shopping.com.onlineshop.service.UserService;

@Controller
public class Mycontroller {

    private static final Logger logger = LoggerFactory.getLogger(Mycontroller.class);

    @Autowired
    private UserService userservice;

    @Autowired
    private ProductService productService;

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @ModelAttribute("currentUser")
    public User currentUser(HttpSession session) {
        return (User) session.getAttribute("currentUser");
    }

    @ModelAttribute("cartCount")
    public int cartCount(HttpSession session) {
        return cartService.cartSize(session);
    }

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("deals", productService.getDealProducts());
        return "home";
    }

    @GetMapping("/deals")
    public String dealsPage(Model model) {
        model.addAttribute("deals", productService.getDealProducts());
        return "deals";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "sign";
    }

    @GetMapping("/forgot-password")
    public String forgotPasswordPage() {
        return "forgot";
    }

    @PostMapping("/forgot-password")
    public String resetPasswordDirect(@RequestParam String usernameOrEmail,
                                      @RequestParam String newPassword,
                                      @RequestParam String confirmPassword,
                                      Model model) {
        var userOptional = userservice.findByUsernameOrEmail(usernameOrEmail);
        if (userOptional.isEmpty()) {
            model.addAttribute("error", "User not found.");
            return "forgot";
        }
        
        String message = userservice.resetPassword(userOptional.get(), newPassword, confirmPassword);
        if (message != null) {
            model.addAttribute("error", message);
            return "forgot";
        }
        
        model.addAttribute("success", "Password reset successfully. Please login with your new password.");
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        Model model,
                        HttpSession session) {
        User user = userservice.login(username, password);
        if (user != null) {
            session.setAttribute("currentUser", user);
            logger.info("User {} logged in successfully", username);
            return "redirect:/home";
        }

        model.addAttribute("error", "Invalid username or password.");
        return "login";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           Model model) {
        String message = userservice.register(username, email, password, confirmPassword);
        if (message != null) {
            model.addAttribute("error", message);
            return "sign";
        }
        return "redirect:/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/products/{id}")
    public String productDetails(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id).orElse(null);
        if (product == null) {
            return "redirect:/home";
        }
        model.addAttribute("product", product);
        return "product";
    }

    @GetMapping("/cart")
    public String cartPage(Model model, HttpSession session) {
        model.addAttribute("cartItems", cartService.getCart(session));
        model.addAttribute("cartTotal", cartService.cartTotal(session));
        return "cart";
    }

    @GetMapping("/cart/add/{id}")
    @ResponseBody
    public String addToCart(@PathVariable Long id, HttpSession session) {
        Product product = productService.getProductById(id).orElse(null);
        if (product == null) {
            return "Product not found";
        }
        cartService.addProduct(session, product);
        return "Product added to cart";
    }

    @PostMapping("/cart/update")
    public String updateCart(@RequestParam Long productId,
                             @RequestParam int quantity,
                             HttpSession session) {
        cartService.updateQuantity(session, productId, quantity);
        return "redirect:/cart";
    }

    @GetMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable Long id, HttpSession session) {
        cartService.removeProduct(session, id);
        return "redirect:/cart";
    }

    @GetMapping("/order")
    public String orderPage(Model model, HttpSession session) {
        if (currentUser(session) == null) {
            return "redirect:/login";
        }
        model.addAttribute("cartItems", cartService.getCart(session));
        model.addAttribute("cartTotal", cartService.cartTotal(session));
        return "order";
    }

    @PostMapping("/order/confirm")
    public String confirmOrder(HttpSession session) {
        User user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        List<CartItem> cartItems = cartService.getCart(session);
        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }
        orderService.placeOrder(user, cartItems);
        cartService.clearCart(session);
        return "redirect:/orders?success=true";
    }

    @GetMapping("/orders")
    public String orderHistory(Model model, HttpSession session, @RequestParam(required = false) String success) {
        User user = currentUser(session);
        if (user == null) {
            return "redirect:/login";
        }
        List<Order> orders = orderService.getOrdersForUser(user);
        model.addAttribute("orders", orders);
        model.addAttribute("success", success != null);
        return "orders";
    }
}
