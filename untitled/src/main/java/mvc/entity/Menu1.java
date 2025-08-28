package mvc.entity;

import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="menu1")
public class Menu1 {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "title")
    private String title;
    @Column(name = "linkmenu")
    private String linkmenu;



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

    public String getLinkmenu() {
        return linkmenu;
    }

    public void setLinkmenu(String linkmenu) {
        this.linkmenu = linkmenu;
    }

    public Menu1() {
    }

    public Menu1(int id, String title, String linkmenu) {
        this.id = id;
        this.title = title;
        this.linkmenu = linkmenu;
    }

    @Override
    public String toString() {
        return "Menu1{" +
                "id=" + id +
                ", title='" + title + '\'' +
                '}';
    }
}
