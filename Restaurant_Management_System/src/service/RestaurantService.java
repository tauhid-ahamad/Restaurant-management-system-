
package service;

import java.util.ArrayList;
import model.FoodItem;

public class RestaurantService {

    
    private ArrayList<FoodItem> foodItems = new ArrayList<>();

   
    public boolean addFood(FoodItem food) {

       
        for (FoodItem item : foodItems) {

            if (item.getId().trim().equalsIgnoreCase(food.getId().trim())) {
                return false;
            }
        }

        
        foodItems.add(food);

        return true;
    }

   
    public ArrayList<FoodItem> getAllFoods() {

        return foodItems;
    }

    
    public FoodItem searchFood(String id) {

        for (FoodItem food : foodItems) {

            if (food.getId().trim().equalsIgnoreCase(id.trim())) {
                return food;
            }
        }

     
        return null;
    }

  
    public boolean updateFood(String id, String name,
                              double price, String category,
                              boolean available) {

        FoodItem food = searchFood(id);

        if (food != null) {

            food.setName(name);
            food.setPrice(price);
            food.setCategory(category);
            food.setAvailable(available);

            return true;
        }

        return false;
    }

    
    public boolean deleteFood(String id) {

        FoodItem food = searchFood(id);

        if (food != null) {

            foodItems.remove(food);

            return true;
        }

        return false;
    }
}
