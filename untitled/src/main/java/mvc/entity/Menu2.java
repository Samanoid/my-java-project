package mvc.entity;

import javax.persistence.*;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name="menu2")
public class Menu2 {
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

    public Menu2() {
    }

    public Menu2(int id, String title, String linkmenu) {
        this.id = id;
        this.title = title;
        this.linkmenu = linkmenu;
    }

    @Override
    public String toString() {
        return "Menu2{" +
                "id=" + id +
                ", title='" + title + '\'' +
                '}';
    }
}

