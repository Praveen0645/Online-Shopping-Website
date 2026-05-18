package Global.shopping.com.onlineshop.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import Global.shopping.com.onlineshop.model.Product;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();

    @PostConstruct
    public void initProducts() {
        products.add(Product.builder()
                .id(1L)
                .name("iPhone 15 Pro Max")
                .description("Latest Apple flagship with advanced camera and A17 Pro chip.")
                .price(139999)
                .image("https://images.unsplash.com/photo-1592286927505-1def25e5e7bb?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(2L)
                .name("Smart Watch")
                .description("Track your fitness, sleep and notifications in style.")
                .price(19999)
                .image("https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(3L)
                .name("MacBook Pro 16\"")
                .description("Powerful laptop with M3 Max chip for professionals and creators.")
                .price(239999)
                .image("https://images.unsplash.com/photo-1517336714731-489689fd1ca8?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(4L)
                .name("Power Bank 20000mAh")
                .description("Ultra-fast charging portable power bank with 65W support.")
                .price(2999)
                .image("https://images.unsplash.com/photo-1609901676725-7186f017a4b7?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(5L)
                .name("Wireless Headphones")
                .description("Noise-cancelling headphones with 20 hours battery life.")
                .price(8999)
                .image("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=800&q=80")
                .featured(false)
                .build());

        products.add(Product.builder()
                .id(6L)
                .name("Leather Backpack")
                .description("Premium leather backpack built for travel and everyday use.")
                .price(4599)
                .image("https://images.unsplash.com/photo-1553062407-98eeb64c6a62?auto=format&fit=crop&w=800&q=80")
                .featured(false)
                .build());

        products.add(Product.builder()
                .id(7L)
                .name("Gaming Mouse")
                .description("RGB gaming mouse with adjustable DPI and ergonomic design.")
                .price(2499)
                .image("https://images.unsplash.com/photo-1517336714731-489689fd1ca8?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(8L)
                .name("4K Smart TV")
                .description("Ultra HD smart TV with streaming apps and voice control.")
                .price(55999)
                .image("https://images.unsplash.com/photo-1517336714731-489689fd1ca8?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(9L)
                .name("Bluetooth Speaker")
                .description("Portable speaker with deep bass and 12-hour playback.")
                .price(3499)
                .image("https://images.unsplash.com/photo-1511376777868-611b54f68947?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(10L)
                .name("Fitness Band")
                .description("Waterproof fitness band with heart rate and sleep tracking.")
                .price(1599)
                .image("https://images.unsplash.com/photo-1519861537321-4a43e5b02a08?auto=format&fit=crop&w=800&q=80")
                .featured(false)
                .build());

        products.add(Product.builder()
                .id(11L)
                .name("DSLR Camera")
                .description("Capture stunning photos with a 24MP sensor and 4K video.")
                .price(64999)
                .image("https://images.unsplash.com/photo-1519183071298-a2962beade7b?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(12L)
                .name("Wireless Charger")
                .description("Fast wireless charger compatible with Qi-enabled devices.")
                .price(1299)
                .image("https://images.unsplash.com/photo-1512499617640-c2f999fe3a5d?auto=format&fit=crop&w=800&q=80")
                .featured(false)
                .build());

        products.add(Product.builder()
                .id(13L)
                .name("Smart Home Camera")
                .description("Wi-Fi home camera with night vision and motion alerts.")
                .price(3599)
                .image("https://images.unsplash.com/photo-1515879218367-8466d910aaa4?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());

        products.add(Product.builder()
                .id(14L)
                .name("Portable Projector")
                .description("Compact mini projector for movies, presentations, and gaming.")
                .price(7999)
                .image("https://images.unsplash.com/photo-1512499617640-c2f999fe3a5d?auto=format&fit=crop&w=800&q=80")
                .featured(false)
                .build());

        products.add(Product.builder()
                .id(15L)
                .name("Noise Cancelling Earbuds")
                .description("True wireless earbuds with active noise cancellation.")
                .price(4999)
                .image("https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=800&q=80")
                .featured(true)
                .build());
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public List<Product> getDealProducts() {
        return products.stream().filter(Product::isFeatured).toList();
    }

    public Optional<Product> getProductById(Long id) {
        return products.stream().filter(product -> product.getId().equals(id)).findFirst();
    }
}
