package com.example.My_projectDEMO.controller;

import com.example.My_projectDEMO.model.Cart;
import com.example.My_projectDEMO.model.Product;
import com.example.My_projectDEMO.service.CartService;
import com.example.My_projectDEMO.service.ProductService;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    // @GetMapping
    // public String viewCart(HttpSession session, Model model) {
    // // Kiểm tra login
    // Object user = session.getAttribute("user");
    // if (user == null) {
    // model.addAttribute("cartItems", null);
    // model.addAttribute("total", 0);
    // model.addAttribute("message", "Bạn chưa đăng nhập. Giỏ hàng đang trống!");
    // return "cart";
    // }

    // // Nếu đã login → dùng userId
    // String sessionId = session.getId();
    // Cart cart = cartService.getCart(sessionId, null);

    // // Tạo danh sách cart items với thông tin sản phẩm đầy đủ
    // List<Map<String, Object>> cartItems = new ArrayList<>();
    // for (var item : cart.getItems()) {
    // Optional<Product> product =
    // productService.getProductById(item.getVariantId().intValue());
    // if (product.isPresent()) {
    // Map<String, Object> cartItemWithProduct = new HashMap<>();
    // cartItemWithProduct.put("cartItem", item);
    // cartItemWithProduct.put("product", product.get());
    // cartItems.add(cartItemWithProduct);
    // }
    // }

    // model.addAttribute("cartItems", cartItems);
    // double total = cart.getItems().stream()
    // .mapToDouble(i -> i.getPriceAtAdd() * i.getQuantity())
    // .sum();
    // model.addAttribute("total", total);

    // return "cart";
    // }
    @GetMapping
    public String viewCart(HttpSession session, Model model) {

        // Lấy sessionId để dùng làm mã giỏ hàng`
        String sessionId = session.getId();

        // Lấy giỏ hàng theo session (dù login hay không đều dùng chung logic)
        Cart cart = cartService.getCart(sessionId, null);

        // Giỏ hàng null thì tạo mới tránh lỗi NullPointerException
        if (cart == null || cart.getItems() == null) {
            model.addAttribute("cartItems", null);
            model.addAttribute("total", 0);
            model.addAttribute("message", "Giỏ hàng của bạn đang trống!");
            return "cart";
        }

        // Danh sách item + thông tin sản phẩm đầy đủ
        List<Map<String, Object>> cartItems = new ArrayList<>();

        for (var item : cart.getItems()) {
            Optional<Product> product = productService.getProductById(
                    item.getVariantId().intValue());

            Map<String, Object> cartItemMap = new HashMap<>();
            cartItemMap.put("cartItem", item);

            // Nếu product không tồn tại → vẫn add để không lỗi UI
            cartItemMap.put("product", product.orElse(null));

            cartItems.add(cartItemMap);
        }

        // Gửi danh sách sang view
        model.addAttribute("cartItems", cartItems);

        // Tổng tiền
        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getPriceAtAdd() * i.getQuantity())
                .sum();

        model.addAttribute("total", total);

        return "cart";
    }

    @PostMapping("/add/{productId}")
    public String addToCart(@PathVariable int productId,
            @RequestParam(defaultValue = "1") int quantity,
            @RequestParam(required = false) String selectedColor,
            @RequestParam(required = false) String selectedSize,
            @RequestParam(required = false) String redirectUrl,
            HttpSession session) {
        String sessionId = session.getId();
        Product product = productService.getProductById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));
        Cart cart = cartService.getCart(sessionId, null);
        cartService.addToCart(cart, (long) productId, quantity, product.getPrice());
        
        // Update cart count in session
        cartService.getCartCount(session);
        
        // Redirect về trang trước hoặc về product detail
        if (redirectUrl != null && !redirectUrl.isEmpty()) {
            return "redirect:" + redirectUrl;
        }
        return "redirect:/products/" + productId;
    }

    @PostMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable int productId, HttpSession session) {
        String sessionId = session.getId();
        Cart cart = cartService.getCart(sessionId, null);
        cartService.removeItem(cart, (long) productId);
        
        // Update cart count in session
        cartService.getCartCount(session);
        
        return "redirect:/cart";
    }

    /**
     * Cập nhật số lượng sản phẩm trong giỏ hàng
     */
    @PostMapping("/update/{productId}")
    public String updateQuantity(@PathVariable int productId,
            @RequestParam int quantity,
            HttpSession session) {
        String sessionId = session.getId();
        Cart cart = cartService.getCart(sessionId, null);

        // Nếu quantity = 0 thì xóa sản phẩm
        if (quantity <= 0) {
            cartService.removeItem(cart, (long) productId);
        } else {
            // Cập nhật số lượng
            cartService.updateQuantity(cart, (long) productId, quantity);
        }
        
        // Update cart count in session
        cartService.getCartCount(session);

        return "redirect:/cart";
    }

    @PostMapping("/clear")
    public String clearCart(HttpSession session) {
        String sessionId = session.getId();
        Cart cart = cartService.getCart(sessionId, null);
        cartService.clearCart(cart);
        
        // Update cart count in session
        cartService.getCartCount(session);
        
        return "redirect:/cart";
    }
}
