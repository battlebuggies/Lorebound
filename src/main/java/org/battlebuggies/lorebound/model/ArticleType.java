package org.battlebuggies.lorebound.model;

import jakarta.persistence.*;

import java.util.List;
import java.util.Set;

@Entity
public class ArticleType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String type;

    @OneToMany(mappedBy = "articleType")
    private List<Article> articles;

    @ManyToMany
    @JoinTable(
            name = "article_type_field",
            joinColumns = @JoinColumn(name = "article_type_id"),
            inverseJoinColumns = @JoinColumn(name = "field_id")
    )
    private Set<TemplateField> fields;

    public ArticleType(int id, String type, List<Article> articles, Set<TemplateField> fields) {
        this.id = id;
        this.type = type;
        this.articles = articles;
        this.fields = fields;
    }

    public ArticleType() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Article> getArticles() {
        return articles;
    }

    public void setArticles(List<Article> articles) {
        this.articles = articles;
    }

    public Set<TemplateField> getFields() {
        return fields;
    }

    public void setFields(Set<TemplateField> fields) {
        this.fields = fields;
    }
}


