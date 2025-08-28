package mvc.entity;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Entity
@Table(name="products")
public class Products {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Название обязательно")
    @Column(name = "title")
    private String title;

    @NotNull(message = "Цена обязательна")
    @Min(value = 0, message = "Цена должна быть положительной")
    @Column(name = "price")
    private Integer price;

    @NotNull(message = "Цена за единицу обязательна")
    @Min(value = 0, message = "Цена за единицу должна быть положительной")
    @Column(name = "unitprice")
    private Integer unitprice;

    @Column(name = "cat_id")
    private Integer catId;

    @Column(name = "brand_id")
    private Integer brandId;

    public Products() {
    }

    public Products(int id, String title, Integer price, Integer unitprice, Integer catId, Integer brandId) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.unitprice = unitprice;
        this.catId = catId;
        this.brandId = brandId;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

    public Integer getUnitprice() { return unitprice; }
    public void setUnitprice(Integer unitprice) { this.unitprice = unitprice; }

    public Integer getCatId() { return catId; }
    public void setCatId(Integer catId) { this.catId = catId; }

    public Integer getBrandId() { return brandId; }
    public void setBrandId(Integer brandId) { this.brandId = brandId; }

    @Override
    public String toString() {
        return "Products{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", unitprice=" + unitprice +
                ", catId=" + catId +
                ", brandId=" + brandId +
                '}';
    }
}
