package mvc.controller;

import mvc.dao.MyAdminDaoInterface;
import mvc.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class MyAdminController {

    @Autowired
    private MyAdminDaoInterface myAdminDaoInterface;


    @RequestMapping("/")
    public String dashboard() {
        return "admin/main"; // admin/dashboard.jsp
    }

    @GetMapping("/admincategory")
    public String categoryPage(Model model) {

        List<Category> categories = myAdminDaoInterface.getAllCategory();
        model.addAttribute("categories", categories);
        return "admin/admincategory";
    }

    @GetMapping("/adminpost")
    public String postPage(Model model) {

        List<Products> products = myAdminDaoInterface.getAllProducts();
        model.addAttribute("products", products);

        return "admin/adminpost";
    }

    @GetMapping("/adminmenu")
    public String menuPage(Model model) {

        List<Menu1> menu1 = myAdminDaoInterface.getAllMenu();
        model.addAttribute("menu1", menu1);

        return "admin/adminmenu";
    }




    @PostMapping("/create")
    public String createCategory(@ModelAttribute("category") Category category) {
        myAdminDaoInterface.save(category);
        return "redirect:/admin/admincategory";
    }
    @GetMapping("/create")
    public String createCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "admin/create";
    }
    @GetMapping("/edit")
    public String editCategoryForm(@RequestParam("id") int id, Model model) {
        Category category = myAdminDaoInterface.getbyid(id);
        model.addAttribute("category", category);
        return "admin/edit"; // путь к JSP: /WEB-INF/view/admin/edit.jsp
    }
    @GetMapping("/delete")
    public String deleteCategory(@RequestParam("id") int id) {
        myAdminDaoInterface.delete(id);
        return "redirect:/admin/admincategory";
    }
    @PostMapping("/update")
    public String update(@ModelAttribute("category") Category category) {
        myAdminDaoInterface.update(category);
        return "redirect:/admin/admincategory";
    }





    @PostMapping("/createprod")
    public String createProduct(@ModelAttribute("products") Products products) {
        myAdminDaoInterface.saveprod(products);
        return "redirect:/admin/adminpost";
    }
    @GetMapping("/admin/createprod")
    public String createProductForm(Model model) {
        model.addAttribute("product", new Products());
        model.addAttribute("categories", myAdminDaoInterface.getAllCategory());
        model.addAttribute("brands", myAdminDaoInterface.getAllBrand());
        return "admin/createprod";
    }
    @GetMapping("/editprod")
    public String editProductForm(@RequestParam("id") int id, Model model) {
        Products products = myAdminDaoInterface.getproductbyid(id);
        model.addAttribute("products", products);
        return "admin/editprod";
    }
    @PostMapping("/updateproduct")
    public String updateProduct(@ModelAttribute Products product) {
        myAdminDaoInterface.updateprod(product);
        return "redirect:/admin/adminpost";
    }

    @GetMapping("/deleteprod")
    public String deleteProduct(@RequestParam("id") int id) {
        myAdminDaoInterface.deleteprod(id);
        return "redirect:/admin/adminpost";
    }

    @PostMapping("/admin/saveprod")
    public String saveProduct(@ModelAttribute Products products) {
        myAdminDaoInterface.save(products);
        return "redirect:/admin/adminpost";
    }






    @PostMapping("/createmenu")
    public String createMenu(@ModelAttribute("menu") Menu1 menu1) {
        myAdminDaoInterface.savemenu(menu1);
        return "redirect:/admin/adminmenu";
    }
    @GetMapping("/createmenu")
    public String createMenuForm(Model model) {
        model.addAttribute("menu", new Menu1());
        return "admin/createmenu";
    }
    @GetMapping("/editmenu")
    public String editMenuForm(@RequestParam("id") int id, Model model) {
        Menu1 menu1 = myAdminDaoInterface.getmenubyid(id);
        model.addAttribute("menu", menu1);
        return "admin/editmenu";
    }
    @PostMapping("/updatemenu")
    public String updateMenu(@ModelAttribute Menu1 menu1) {
        myAdminDaoInterface.updatemenu(menu1);
        return "redirect:/admin/adminmenu";
    }

    @GetMapping("/deletemenu")
    public String deleteMenu(@RequestParam("id") int id) {
        myAdminDaoInterface.deletemenu(id);
        return "redirect:/admin/adminmenu";
    }




    @GetMapping("/adminorder")
    public String viewOrders(Model model) {

        List<Order> orders = myAdminDaoInterface.getAllOrders();
        model.addAttribute("orders", orders);

        return "admin/adminorder";
    }

    @GetMapping("/orderdetail/{id}")
    public String showorderPath(@PathVariable int id, Model model) {

        List<Order> orders = myAdminDaoInterface.getAllOrders();
        model.addAttribute("orders", orders);

        List<OrderItem> orderItems = myAdminDaoInterface.getAllOrdersItem();
        model.addAttribute("orders", orderItems);

        return "orderdetail";
    }
}
