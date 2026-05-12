package es.uniovi.reflection.met_55.compliant.cmu_examples.sol1;

import java.util.List;

public class Client {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        List<String> items = inv.getStock();
        System.out.println(items.size());
    }
}