package mvc.controller;

import mvc.dao.MyDaoInterface;
import mvc.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.*;

@Controller
public class MyController {

    @Autowired
    private MyDaoInterface myDaoInterface;


    @RequestMapping("/")
    public String index(Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        List<Category> getcategory = myDaoInterface.getcategory();
        model.addAttribute("category", getcategory);

        List<Category2> getcategory2 = myDaoInterface.getcategory2();
        model.addAttribute("category2", getcategory2);

        List<Products> products = myDaoInterface.getproducts();
        model.addAttribute("products", products);

        List<Brand> brands = myDaoInterface.getBrand();
        model.addAttribute("brands", brands);

        return "/index";

    }

    @RequestMapping("/shop")
    public String shop(Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        List<Category> getcategory = myDaoInterface.getcategory();
        model.addAttribute("category", getcategory);

        List<Category2> getcategory2 = myDaoInterface.getcategory2();
        model.addAttribute("category", getcategory2);

        List<Products> products = myDaoInterface.getproducts();
        model.addAttribute("products", products);

        List<Brand> brands = myDaoInterface.getBrand();
        model.addAttribute("brands", brands);

        return "/shop";

    }

    @RequestMapping("/blog")
    public String blog(Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        return "/blog";

    }

    @RequestMapping("/404")
    public String d404(Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        return "/404";

    }

    @RequestMapping("/contact")
    public String contact(Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        return "/contact";

    }

    @RequestMapping("/checkout")
    public String checkout(Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        return "/checkout";

    }

    @RequestMapping("/login")
    public String login(Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        return "/login";

    }

    @RequestMapping("/category/{id}")
    public String getProductsByCategoryId(@PathVariable("id") int id, Model model){

        List<Products> filteredProducts = myDaoInterface.getProductsByCategoryId(id);
        model.addAttribute("products", filteredProducts);

        List<Category> getcategory = myDaoInterface.getcategory();
        model.addAttribute("category", getcategory);

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        List<Brand> brands = myDaoInterface.getBrand();
        model.addAttribute("brands", brands);

        return "category";
    }

    @RequestMapping("/category2/{catId}")
    public String getProductsByCategory2Id(@PathVariable int catId, Model model) {

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        List<Category> getcategory = myDaoInterface.getcategory();
        model.addAttribute("category", getcategory);

        List<Category2> getcategory2 = myDaoInterface.getcategory2();
        model.addAttribute("category", getcategory2);

        List<Products> products = myDaoInterface.getproducts();
        model.addAttribute("products", products);

        List<Brand> brands = myDaoInterface.getBrand();
        model.addAttribute("brands", brands);

        return "category2";
    }

    @RequestMapping("/brand/{id}")
    public String getProductsByBrandId(@PathVariable("id") int id, Model model) {

        List<Products> filteredProducts = myDaoInterface.getProductsByBrandId(id);
        model.addAttribute("products", filteredProducts);

        List<Category> getcategory = myDaoInterface.getcategory();
        model.addAttribute("category", getcategory);

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        List<Brand> brands = myDaoInterface.getBrand();
        model.addAttribute("brands", brands);

        return "brand";
    }

//    @RequestMapping("/productdetail/{id}")
//    public String getproductdetail (@PathVariable int id , Model model){
//
//        List<Category> getcategory = myDaoInterface.getcategory();
//        model.addAttribute("category", getcategory);
//
//        List<Menu1> menu1 = myDaoInterface.menu1();
//        model.addAttribute("menu1", menu1);
//
//        List<Menu2> menu2 = myDaoInterface.menu2();
//        model.addAttribute("menu2", menu2);
//
//        List<Brand> brands = myDaoInterface.getBrand();
//        model.addAttribute("brands", brands);
//
//        Products products1 = myDaoInterface.getProductById(id);
//        model.addAttribute("products1", products1);
//
//        List<Products> products = myDaoInterface.getproducts();
//        model.addAttribute("products", products);
//
//        return "productdetail"; // JSP: /WEB-INF/jsp/news_detail.jsp
//    }
//
//
//
//    @GetMapping("/productdetail")
//    public String showProduct(@RequestParam("id") int id, Model model) {
//        Products product = myDaoInterface.getProductById(id);
//        model.addAttribute("product", product);
//        model.addAttribute("comments", myDaoInterface.getCommentsByProductId(id));
//        model.addAttribute("newComment", new Comment());
//        return "productdetail";
//    }
//
//    @PostMapping("/addComment")
//    public String addComment(@ModelAttribute("newComment") Comment comment,
//                             @RequestParam("productId") int productId) {
//        Products product = myDaoInterface.getProductById(productId);
//        comment.setProduct(product);
//        myDaoInterface.save(comment);
//        return "redirect:/productdetail?id=" + productId;
//    }

    @GetMapping("/productdetail/{id}")
    public String showProductPath(@PathVariable int id, Model model) {
        Products product = myDaoInterface.getProductById(id);
        model.addAttribute("product", product);
        model.addAttribute("comments", myDaoInterface.getCommentsByProductId(id));
        model.addAttribute("newComment", new Comment());

        model.addAttribute("menu1", myDaoInterface.menu1());
        model.addAttribute("menu2", myDaoInterface.menu2());
        model.addAttribute("category", myDaoInterface.getcategory());
        model.addAttribute("brands", myDaoInterface.getBrand());

        return "productdetail";
    }

    @PostMapping("/addcomment")
    public String addComment(@ModelAttribute("comment") Comment comment,
                             @RequestParam("productId") int productId) {

        Products product = myDaoInterface.getById(productId);
        comment.setProduct(product);

        // 👇 Добавь эту строку, если ещё не добавил
        comment.setCreatedAt(new Date());

        myDaoInterface.save(comment);
        return "redirect:/productdetail/" + productId;
    }

    @PostMapping("/saveComment")
    public String saveComment(@RequestParam("productId") int productId,
                              @RequestParam("author") String author,
                              @RequestParam("text") String text) {
        Products product = myDaoInterface.getProductById(productId);

        Comment comment = new Comment();
        comment.setAuthor(author);
        comment.setText(text);
        comment.setProduct(product);

        myDaoInterface.saveComment(comment);

        return "redirect:/productdetail/" + productId;
    }

    @GetMapping ("/addToCart/{id}")
    public String addToCart(@PathVariable("id") int id, HttpSession session) {

        Products product = myDaoInterface.getProductById(id);

        Cart existingItem = myDaoInterface.getCartItem(id, 1);

        if (existingItem != null) {
            existingItem.setQty(existingItem.getQty() + 1);
            myDaoInterface.updateCart(existingItem);
        } else {
            Cart newItem = new Cart();
           // newItem.getUsers(id);
            newItem.setProduct_id(id);
            newItem.setQty(1);
            newItem.setPrice(product.getPrice());
            newItem.setTitle(product.getTitle());
            myDaoInterface.insertCart(newItem);
        }

        return "redirect:/cart";
    }





    @RequestMapping("/cart")
    public String showCart(Model model) {

        List<Cart> cart = myDaoInterface.getcart();
        model.addAttribute("cart", cart);

        List<Category> getcategory = myDaoInterface.getcategory();
        model.addAttribute("category", getcategory);

        List<Menu1> menu1 = myDaoInterface.menu1();
        model.addAttribute("menu1", menu1);

        List<Menu2> menu2 = myDaoInterface.menu2();
        model.addAttribute("menu2", menu2);

        List<Brand> brands = myDaoInterface.getBrand();
        model.addAttribute("brands", brands);

        return "cart"; // JSP-файл: /WEB-INF/views/productcart.jsp
    }

//    @RequestMapping("/delete/{id}")
//    public String deleteFromCart(@PathVariable("id") int id) {
//        myDaoInterface.deleteById(id);
//        return "redirect:/cartajax";
//    }

//    @GetMapping("/deleteajax/{id}")
//    public String deletep(@PathVariable("id") int id, HttpSession session, Model model) {
//        myDaoInterface.deleteById(id);
//
//        List<Cart> cartList =   myDaoInterface.getcart();
//        model.addAttribute("cart", cartList);
//
//        return "cartajax";
//    }

    @RequestMapping("/deleteajax")
    public String deletep(@RequestParam("id") int id, HttpSession session,Model model) {
        myDaoInterface.deleteById(id);

        List<Cart> cartList =   myDaoInterface.getcart();
        model.addAttribute("cart", cartList);

        return "cartajax";
    }

    @RequestMapping("/plusajax")
    public String plus(@RequestParam("id") int id, HttpSession session,Model model) {
        myDaoInterface.incrementQuantity(id);
        List<Cart> cartList =   myDaoInterface.getcart();
        model.addAttribute("cart", cartList);
        return "cartajax";
    }

    @RequestMapping("/minusjax")
    public String incrementQuantity2(@RequestParam("id") int id, HttpSession session,Model model) {
        myDaoInterface.incrementQuantity2(id);

        List<Cart> cartList =   myDaoInterface.getcart();
        model.addAttribute("cart", cartList);
        return "cartajax";
    }
//
//    @RequestMapping("/minus/{id}")
//    public String incrementQuantity2(@PathVariable("id") int id) {
//        myDaoInterface.incrementQuantity2(id);
//        return "redirect:/cart";
//    }

    @RequestMapping(value = "/cartajax", method = RequestMethod.GET)
    public String cartajax(@RequestParam("id") int id, Model model) {


        Products product = myDaoInterface.getProductById(id);

        Cart existingItem = myDaoInterface.getCartItem(id, 1);

        if (existingItem != null) {
            existingItem.setQty(existingItem.getQty() + 1);
            myDaoInterface.updateCart(existingItem);
        } else {
            Cart newItem = new Cart();
          //  newItem.getUsers(id);
            newItem.setProduct_id(id);
            newItem.setQty(1);
            newItem.setPrice(product.getPrice());
            newItem.setTitle(product.getTitle());
            myDaoInterface.insertCart(newItem);
        }

        List<Cart> cartList =   myDaoInterface.getcart();
        model.addAttribute("cart", cartList);

        // Вернём JSP для модального окна
        return "cartajax"; // /WEB-INF/views/cartajax.jsp
    }



    @GetMapping("/updateCart")
    public String updateCart(@RequestParam("id") int id,
                             @RequestParam("action") String action) {

        Cart cart = myDaoInterface.getCartItem(id);

        if (cart != null) {
            int qty = cart.getQty();

            if ("plus".equals(action)) {
                qty++;
            } else if ("minus".equals(action) && qty > 1) {
                qty--;
            }

            cart.setQty(qty);
            myDaoInterface.updateCart(cart);
        }

        return "redirect:/cartajax";
    }





    @PostMapping("/checkout")
    public String checkout(HttpSession session) {
        Users user = (Users) session.getAttribute("user");

        if (user == null) {
            // если не авторизован
            return "redirect:/login";
        }

        // получаем корзину пользователя
        List<Cart> cartItems = myDaoInterface.getCartByUser(user.getId());

        if (cartItems == null || cartItems.isEmpty()) {
            return "redirect:/cart"; // корзина пуста
        }

        // создаём заказ
        Order order = new Order();
        order.setUser(user);
        // order.setOrderDate(new Date());
        order.setStatus("NEW");

        double total = 0.0;

        // добавляем товары в заказ
        List<OrderItem> orderItems = new ArrayList<>();
        for (Cart c : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
          //  oi.setProduct(c.getProduct());
            oi.setQty(c.getQty());
           // oi.setPrice(c.getProduct().getPrice());

            orderItems.add(oi);
        }

        order.setItems(orderItems);

        // сохраняем заказ
        myDaoInterface.saveOrder(order);

        // чистим корзину
        myDaoInterface.clearCart(user.getId());

        return "redirect:/orders"; // перенаправляем на страницу заказов
    }



}
