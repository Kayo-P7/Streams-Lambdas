package streamTestCategory;

import streamTestCategory.enums.Category;

public class Produto {

    private Category category;
    private String name;
    private Double price;

    public Produto() {
    }

    public Produto(Category category, String name, Double price) {
        this.category = category;
        this.name = name;
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Produto|" +
                " Category: " + category +
                " Name: " + name +
                " Price: " + price;
    }
}
