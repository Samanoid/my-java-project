package mvc.dao;

import mvc.entity.*;

import java.util.List;

public interface MyDaoInterface {

    public List<Menu1> menu1();
    public List<Menu2> menu2();
    public List<Products> getproducts();
    public List<Brand> getBrand();
    public  Products getProductById(int id);
    public List<Category> getcategory();
    public List<Category2> getcategory2();
    public List<Products> getProductsByCategoryId(int catId);
    public List<Products> getProductsByCategory2Id(int catId);
    public List<Products> getProductsByBrandId(int catId);
    void save(Comment comment);
    public List<Comment> getCommentsByProductId(int productId);
    public Products getById(int productId);
    void saveComment(Comment comment);


    void addToCart(int productId, int userId);
    public List<Cart> getcart();
    public void save(Cart cart);
    public void incrementQuantity(int id);
    public void incrementQuantity2(int id);
    Cart getCartItem(int userId);
    public void insertCart(Cart cart);

    Cart getCartById(int id);

    void updateCart(Cart cart);
    public void deleteById(int id);

    Cart getCartItem(int i, int id);


    void clearCart(int userId);
    List<Cart> getCartByUser(int userId);
    void clearCartByUser(int userId);
    void saveOrder(Order order);
}
