package mvc.dao;

import mvc.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class MyDao implements MyDaoInterface {

    private final SessionFactory sessionFactory;

    public MyDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    @Transactional
    public List<Menu1> menu1() {
        Session session = sessionFactory.getCurrentSession();
        Query<Menu1> query = session.createQuery("from Menu1", Menu1.class);
        return query.getResultList();
    }

    @Override
    @Transactional
    public List<Menu2> menu2() {
        Session session = sessionFactory.getCurrentSession();
        Query<Menu2> query = session.createQuery("from Menu2", Menu2.class);
        return query.getResultList();
    }

    @Override
    @Transactional
    public List<Products> getproducts() {
        Session session = sessionFactory.getCurrentSession();
        Query<Products> usersQuery = session.createQuery("from Products ",Products.class);
        List<Products> prod = usersQuery.getResultList();
        return  prod;
    }

    @Override
    @Transactional
    public Products getProductById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Products.class, id);
    }

    @Override
    @Transactional
    public List<Category> getcategory() {
        Session session = sessionFactory.getCurrentSession();
        Query<Category> populas_postsQuery = session.createQuery("from Category",Category.class);
        List<Category> getcategory = populas_postsQuery.getResultList();
        return getcategory;
    }

    @Override
    @Transactional
    public List<Category2> getcategory2() {
        Session session = sessionFactory.getCurrentSession();
        Query<Category2> populas_postsQuery = session.createQuery("from Category2",Category2.class);
        List<Category2> getcategory2 = populas_postsQuery.getResultList();
        return getcategory2;
    }

    @Override
    @Transactional
    public List<Brand> getBrand() {
        Session session = sessionFactory.getCurrentSession();
        Query<Brand> populas_postsQuery2 = session.createQuery("from Brand",Brand.class);
        List<Brand> getBrand = populas_postsQuery2.getResultList();
        return getBrand;
    }

    @Override
    @Transactional
    public List<Products> getProductsByCategoryId(int catId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Products p WHERE p.catId = :catId", Products.class)
                .setParameter("catId", catId)
                .list();
    }

    @Override
    @Transactional
    public List<Products> getProductsByCategory2Id(int catId) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "FROM mvc.entity.Products n WHERE n.category.id = :catId";
        return session.createQuery(hql, Products.class)
                .setParameter("catId", catId)
                .getResultList();
    }

    @Transactional
    @Override
    public List<Products> getProductsByBrandId(int brandId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Products p WHERE p.brandId = :brandId", Products.class)
                .setParameter("brandId", brandId)
                .list();
    }



    @Override
    @Transactional
    public void save(Comment comment) {
        sessionFactory.getCurrentSession().save(comment);
    }

    @Override
    @Transactional
    public List<Comment> getCommentsByProductId(int productId) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Comment c WHERE c.product.id = :productId", Comment.class)
                .setParameter("productId", productId)
                .list();
    }

    @Override
    public Products getById(int id) {
        return sessionFactory.getCurrentSession().get(Products.class, id);
    }
    @Transactional
    public void saveComment(Comment comment) {
        Session session = sessionFactory.getCurrentSession();
        session.save(comment);
    }





    @Override
    @Transactional
    public void addToCart(int productId, int userId) {
        Session session = sessionFactory.getCurrentSession();

        Query<Cart> query = session.createQuery(
                "FROM Products p WHERE p.brand.id = :brandId", Cart.class);
        query.setParameter("productId", productId);
        query.setParameter("userId", userId);

        Cart cartItem = query.uniqueResult();
        Products product = session.get(Products.class, productId);

    }

    @Override
    @Transactional
    public void insertCart(Cart cart) {
        sessionFactory.getCurrentSession().save(cart);
    }


    public void updateQty(Cart c) {
        sessionFactory.getCurrentSession().update(c);
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        Session session = sessionFactory.getCurrentSession();
        Cart item = session.get(Cart.class, id);
        if (item != null) {
            session.delete(item);
        }
    }

    @Override
    public Cart getCartItem(int i, int id) {
        return sessionFactory.getCurrentSession()
                .get(Cart.class, id);
    }

    @Override
    @Transactional
    public void incrementQuantity(int id) {
        Session session = sessionFactory.getCurrentSession();
        Cart item = session.get(Cart.class, id);

        if (item != null) {
            item.setQty(item.getQty() + 1);
           // double unitPrice = item.getProduct().getPrice();
           // item.setPrice((int)(unitPrice * item.getQty()));
            session.update(item);
        }
    }

    @Override
    @Transactional
    public void incrementQuantity2(int id) {
        Session session = sessionFactory.getCurrentSession();
        Cart item = session.get(Cart.class, id);
        if (item != null && item.getQty() > 1) {
            item.setQty(item.getQty() - 1);
          //  double unitPrice = item.getProduct().getPrice();
          // item.setPrice((int)(unitPrice * item.getQty()));
            session.update(item);
        }
    }

    @Override
    public Cart getCartItem(int userId) {
        return sessionFactory.getCurrentSession()
                .get(Cart.class, userId);
    }

    @Override
    @Transactional
    public List<Cart> getcart() {
        Session session = sessionFactory.getCurrentSession();
        Query<Cart> populas_postsQuery = session.createQuery("from Cart",Cart.class);
        List<Cart> getcart = populas_postsQuery.getResultList();
        return getcart;
    }

    @Override
    @Transactional
    public void save(Cart cart) {
        sessionFactory.getCurrentSession().save(cart);
    }


    @Override
    public Cart getCartById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Cart.class, id);
    }

    @Override
    public void updateCart(Cart cart) {
        Session session = sessionFactory.getCurrentSession();
        session.update(cart);
    }


    @Override
    @Transactional
    public void clearCart(int userId) {
        sessionFactory.getCurrentSession()
                .createQuery("DELETE FROM Cart c WHERE c.user.id = :userId")
                .setParameter("userId", userId)
                .executeUpdate();
    }


    @Override
    @Transactional
    public List<Cart> getCartByUser(int userId) {
        Session session = sessionFactory.getCurrentSession();
        Query<Cart> query = session.createQuery(
                "FROM Cart c WHERE c.user.id = :userId", Cart.class
        );
        query.setParameter("userId", userId);
        return query.getResultList();
    }

    @Override
    @Transactional
    public void clearCartByUser(int userId) {
        Session session = sessionFactory.getCurrentSession();
        Query query = session.createQuery("DELETE FROM Cart c WHERE c.user.id = :userId");
        query.setParameter("userId", userId);
        query.executeUpdate();
    }

    @Override
    @Transactional
    public void saveOrder(Order order) {
        Session session = sessionFactory.getCurrentSession();
        session.save(order);
    }

}
