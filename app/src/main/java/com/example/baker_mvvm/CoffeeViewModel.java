package com.example.baker_mvvm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class CoffeeViewModel extends ViewModel {
    private final MutableLiveData<List<CoffeeProduct>> coffeeList = new MutableLiveData<>();

    public LiveData<List<CoffeeProduct>> getCoffeeList() {
        if (coffeeList.getValue() == null) {
            loadCoffee();
        }
        return coffeeList;
    }

    private void loadCoffee() {
        List<CoffeeProduct> list = new ArrayList<>();
        list.add(new CoffeeProduct("Espresso", "Strong and bold concentrated coffee.", "$3.00", R.drawable.espresso));
        list.add(new CoffeeProduct("Americano", "Espresso with hot water.", "$3.50", R.drawable.americano));
        list.add(new CoffeeProduct("Caffè Latte", "Espresso with steamed milk and a light layer of foam.", "$4.50", R.drawable.latte));
        list.add(new CoffeeProduct("Cappuccino", "Equal parts espresso, steamed milk, and milk foam.", "$4.50", R.drawable.cappucinno));
        list.add(new CoffeeProduct("Caramel Macchiato", "Espresso with vanilla syrup, milk, and caramel drizzle.", "$5.00", R.drawable.caramel));
        list.add(new CoffeeProduct("Mocha", "Espresso with chocolate sauce, steamed milk, and whipped cream.", "$5.00", R.drawable.mocha));
        list.add(new CoffeeProduct("Flat White", "Concentrated espresso with velvety steamed milk.", "$4.50", R.drawable.flatwhite));
        list.add(new CoffeeProduct("Iced Coffee", "Chilled coffee served over ice.", "$3.50", R.drawable.icedcoffee));
        list.add(new CoffeeProduct("Cold Brew", "Coffee steeped in cold water for 12-24 hours.", "$4.00", R.drawable.coldbrew));
        list.add(new CoffeeProduct("Affogato", "A scoop of vanilla gelato or ice cream topped with a shot of hot espresso.", "$6.00", R.drawable.affogato));
        coffeeList.setValue(list);
    }
}
