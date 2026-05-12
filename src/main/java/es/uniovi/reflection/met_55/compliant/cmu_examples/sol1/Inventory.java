package es.uniovi.reflection.met_55.compliant.cmu_examples.sol1;

import java.util.List;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Enumeration;

public class Inventory {
    private final Hashtable<String, Integer> items;
    public Inventory() {
        items = new Hashtable<String, Integer>();
    }

    public List<String> getStock() {
        List<String> stock = new ArrayList<String>();
        Integer noOfItems; // Number of items left in the inventory
        Enumeration itemKeys = items.keys();
        while (itemKeys.hasMoreElements()) {
            Object value = itemKeys.nextElement();

            if((noOfItems = items.get(value)) == 0) {
                stock.add((String)value);
            }
        }
        return stock; // Return list (possibly zero-length)
    }
}


