package org.skypro.skyshop.product;

import org.skypro.skyshop.marketing.Searchable;

public abstract class Product implements Searchable {

    protected final String name;


    public Product(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть пустым!");
        }

        this.name = name;

    }

    public String getName() {
        return this.name;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();

    @Override
    public String toString() {
        return (name + ". ");
    }

    @Override
    public String getSearchTerm() {
        return "\n"+ this.name + "\nPRODUCT";
    }

    @Override
    public String getContentType() {
        return "PRODUCT";
    }

    @Override
    public String getStringRepresentation() {
        return this.name;
    }

}
