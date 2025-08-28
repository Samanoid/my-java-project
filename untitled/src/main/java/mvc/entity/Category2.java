package mvc.entity;


import javax.persistence.*;

@Entity
@Table(name="category2")
public class Category2 {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "title")
    private String title;
    @Column(name = "cat_id")
    private String cat_id;

    public Category2(int id, String title, String cat_id) {
        this.id = id;
        this.title = title;
        this.cat_id = cat_id;
    }

    public Category2() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCat_id() {
        return cat_id;
    }

    public void setCat_id(String cat_id) {
        this.cat_id = cat_id;
    }
}
