package ru.bsuedu.cad.lab;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ConcreteCategoryProvider implements CategoryProvider {

    @Override
    public List<Category> getCategories() {
        List<Category> categories = new ArrayList<>();

        categories.add(new Category(10, "Pet food and toys", "Products for pets"));
        categories.add(new Category(11, "Cat products", "Products for cats"));
        categories.add(new Category(12, "Bird products", "Products for birds"));

        return categories;
    }
}