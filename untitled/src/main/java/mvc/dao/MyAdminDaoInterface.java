package mvc.dao;

import mvc.entity.*;

import java.util.List;

public interface MyAdminDaoInterface {



    void save(Category category);
    void save(Products products);
    void saveprod(Products products);
    void savemenu(Menu1 menu1);

    List<Category> getAllCategory();
    List<Brand> getAllBrand();
    List<Products> getAllProducts();
    List<Menu1> getAllMenu();

    void update(Category category);
    void updateprod(Products products);
    void updatemenu(Menu1 menu1);

    Category getbyid(int id);
    Products getproductbyid(int id);
    Brand getbrandbyid(int id);
    Menu1 getmenubyid(int id);

    void delete(int id);
    void deleteprod(int id);
    void deletemenu(int id);


    List<Order> getAllOrders();
    List<OrderItem> getAllOrdersItem();
    Order getOrderById(int id);
}
