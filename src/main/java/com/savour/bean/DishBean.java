package com.savour.bean;

import com.savour.dao.CategoryDAO;
import com.savour.dao.DishDAO;
import com.savour.model.Category;
import com.savour.model.Dish;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

@Named("dishBean")
@SessionScoped
public class DishBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // --- Fields ---
    private List<Dish> dishes;
    private List<Dish> filteredDishes;
    private Dish selectedDish;
    private String searchTerm = "";
    private int selectedCategoryId = 0;
    private List<Category> categories;

    private final DishDAO dishDAO = new DishDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    // --- Initialisation ---

    @PostConstruct
    public void loadDishes() {
        dishes = dishDAO.findAll();
        filteredDishes = dishDAO.findAll();
        categories = categoryDAO.findAll();
        selectedDish = new Dish();
        searchTerm = "";
        selectedCategoryId = 0;
    }

    // --- Phase 3: Search & Filter ---

    /**
     * Ajax listener for keyup on the search input.
     * Filters by name, then applies any active category filter on top.
     */
    public void searchDishes(AjaxBehaviorEvent event) {
        applyFilters();
    }

    /**
     * Ajax listener for change on the category dropdown.
     * Clears search term and filters by category.
     */
    public void filterByCategory(AjaxBehaviorEvent event) {
        searchTerm = "";
        applyFilters();
    }

    /**
     * Shared filtering logic — applies both searchTerm and selectedCategoryId.
     */
    private void applyFilters() {
        List<Dish> base;

        // Step 1: filter by name
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            base = dishes;
        } else {
            base = dishDAO.searchByName(searchTerm.trim());
        }

        // Step 2: filter by category on top of name filter
        if (selectedCategoryId != 0) {
            final int catId = selectedCategoryId;
            base = base.stream()
                    .filter(d -> d.getCategoryId() == catId)
                    .collect(Collectors.toList());
        }

        filteredDishes = base;
    }

    /**
     * Returns up to 6 dishes for the home page featured section.
     */
    public List<Dish> getFeaturedDishes() {
        if (dishes == null || dishes.isEmpty()) return dishes;
        return dishes.subList(0, Math.min(6, dishes.size()));
    }

    // --- Phase 4: CRUD ---

    /** Inserts the selectedDish as a new record, then refreshes the list. */
    public void addDish() {
        dishDAO.insert(selectedDish);
        loadDishes();
    }

    /** Updates the selectedDish record, then refreshes the list. */
    public void updateDish() {
        dishDAO.update(selectedDish);
        loadDishes();
    }

    /** Deletes the dish with the given id, then refreshes the list. */
    public void deleteDish(int dishId) {
        dishDAO.delete(dishId);
        loadDishes();
    }

    /** Loads an existing dish into the form for editing. */
    public void editDish(Dish dish) {
        // Copy fields so the original list entry is not mutated mid-session
        Dish copy = new Dish();
        copy.setDishId(dish.getDishId());
        copy.setDishName(dish.getDishName());
        copy.setDescription(dish.getDescription());
        copy.setPrice(dish.getPrice());
        copy.setCategoryId(dish.getCategoryId());
        copy.setImageUrl(dish.getImageUrl());
        this.selectedDish = copy;
    }

    /** Resets the form to a blank new dish. */
    public void prepareNewDish() {
        selectedDish = new Dish();
    }

    // --- Getters & Setters ---

    public List<Dish> getDishes() { return dishes; }
    public void setDishes(List<Dish> dishes) { this.dishes = dishes; }

    public List<Dish> getFilteredDishes() { return filteredDishes; }
    public void setFilteredDishes(List<Dish> filteredDishes) { this.filteredDishes = filteredDishes; }

    public Dish getSelectedDish() { return selectedDish; }
    public void setSelectedDish(Dish selectedDish) { this.selectedDish = selectedDish; }

    public String getSearchTerm() { return searchTerm; }
    public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }

    public int getSelectedCategoryId() { return selectedCategoryId; }
    public void setSelectedCategoryId(int selectedCategoryId) { this.selectedCategoryId = selectedCategoryId; }

    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }
}
