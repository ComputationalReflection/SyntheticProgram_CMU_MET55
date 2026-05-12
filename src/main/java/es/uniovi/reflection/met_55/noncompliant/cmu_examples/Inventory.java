package es.uniovi.reflection.met_55.noncompliant.cmu_examples;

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
        Enumeration itemKeys = items.keys();
        while (itemKeys.hasMoreElements()) {
            Object value = itemKeys.nextElement();
            if((items.get(value)) == 0) {
                stock.add((String)value);
            }
        }

        if(items.size() == 0) {
            return null;
        } else {
            return stock;
        }
    }
}


