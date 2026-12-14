package org.battlebuggies.lorebound.model;

import jakarta.persistence.*;
/**
Keeps all the values for the template attributes
 */
@Entity
public class FieldValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String value;

    @ManyToOne
    @JoinColumn(name = "template_field_id")
    private TemplateField templateField;

    @ManyToOne
    @JoinColumn(name = "article_id")
    private Article article;

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public TemplateField getTemplateField() {
        return templateField;
    }

    public void setTemplateField(TemplateField templateField) {
        this.templateField = templateField;
    }

    public Article getArticle() {
        return article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public FieldValue(int id, String value, TemplateField templateField, Article article) {
        this.id = id;
        this.value = value;
        this.templateField = templateField;
        this.article = article;
    }

    public FieldValue() {

    }
}
