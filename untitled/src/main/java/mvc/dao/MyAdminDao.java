package mvc.dao;

import mvc.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class MyAdminDao implements MyAdminDaoInterface {

    @Autowired
    private SessionFactory sessionFactory;




    @Transactional
    public void save(Category category) {
        sessionFactory.getCurrentSession().save(category);
    }
    @Transactional
    public void save(Products products) {
        sessionFactory.getCurrentSession().save(products);
    }

    @Override
    public void saveprod(Products products) {

    }

    @Transactional
    public void savemenu(Menu1 menu1) {
        sessionFactory.getCurrentSession().save(menu1);
    }
    @Transactional
    public void saveProduct(Products product) {
        sessionFactory.getCurrentSession().save(product);
    }



    @Override
    @Transactional
    public List<Category> getAllCategory() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Category", Category.class)
                .getResultList();
    }
    @Override
    @Transactional
    public List<Brand> getAllBrand() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Brand", Brand.class)
                .getResultList();
    }
    @Transactional(readOnly = true)
    public List<Products> getAllProducts() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Products", Products.class).list();
    }
    @Transactional
    public List<Menu1> getAllMenu() {
        return sessionFactory.getCurrentSession().createQuery("from Menu1", Menu1.class).list();
    }




    @Transactional
    @Override
    public void update(Category category) {
        sessionFactory.getCurrentSession().update(category);
    }
    @Transactional
    @Override
    public void updateprod(Products product) {
        sessionFactory.getCurrentSession().update(product);
    }
    @Transactional
    @Override
    public void updatemenu(Menu1 menu1) {
        sessionFactory.getCurrentSession().update(menu1);
    }


    @Transactional
    @Override
    public Category getbyid(int id) {
        return sessionFactory.getCurrentSession().get(Category.class, id);
    }
    @Transactional
    @Override
    public Products getproductbyid(int id) {
        return sessionFactory.getCurrentSession().get(Products.class, id);
    }
    @Transactional
    @Override
    public Menu1 getmenubyid(int id) {
        return sessionFactory.getCurrentSession().get(Menu1.class, id);
    }
    @Transactional
    @Override
    public Brand getbrandbyid(int id) {
        return sessionFactory.getCurrentSession().get(Brand.class, id);
    }

    @Transactional
    @Override
    public void delete(int id) {
        Category category = sessionFactory.getCurrentSession().get(Category.class, id);
        if (category != null) {
            sessionFactory.getCurrentSession().delete(category);
        }
    }
    @Transactional
    @Override
    public void deleteprod(int id) {
        Products products = sessionFactory.getCurrentSession().get(Products.class, id);
        if (products != null) {
            sessionFactory.getCurrentSession().delete(products);
        }
    }
    @Transactional
    @Override
    public void deletemenu(int id) {
        Menu1 menu1 = sessionFactory.getCurrentSession().get(Menu1.class, id);
        if (menu1 != null) {
            sessionFactory.getCurrentSession().delete(menu1);
        }
    }



    @Override
    @Transactional
    public List<Order> getAllOrders() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Order", Order.class)
                .list();
    }

    @Override
    @Transactional
    public List<OrderItem> getAllOrdersItem() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM OrderItem", OrderItem.class)
                .list();
    }

    @Override
    @Transactional
    public Order getOrderById(int id) {
        return sessionFactory.getCurrentSession().get(Order.class, id);
    }

}