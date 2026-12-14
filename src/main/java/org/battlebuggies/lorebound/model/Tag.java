package org.battlebuggies.lorebound.model;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Tag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToMany(mappedBy = "tags")
    private Set<Article> articles;

    private String title;

    public Tag(int id, Set<Article> articles, String title) {
        this.id = id;
        this.articles = articles;
        this.title = title;
    }

    public Tag(){

    }

    public Tag(String title) {
        this.title = title;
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
}
