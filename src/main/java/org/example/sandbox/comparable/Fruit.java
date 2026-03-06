package org.example.sandbox.comparable;

import java.util.Comparator;

public class Fruit implements Comparable<Fruit> {
    private String fruitName;
    private int fruitQty;

    public Fruit(String fruitName, int fruitQty) {
        this.fruitName = fruitName;
        this.fruitQty = fruitQty;
    }

    public String getFruitName() {
        return fruitName;
    }

    public void setFruitName(String fruitName) {
        this.fruitName = fruitName;
    }

    public int getFruitQty() {
        return fruitQty;
    }

    public void setFruitQty(int fruitQty) {
        this.fruitQty = fruitQty;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Fruit {");
        sb.append("fruitName='").append(fruitName).append('\'');
        sb.append(", fruitQty=").append(fruitQty);
        sb.append('}');
        return sb.toString();
    }

    private static final Comparator<Fruit> COMPARATOR =
            Comparator.comparing(Fruit::getFruitName)
                    .thenComparingInt(Fruit::getFruitQty);

    @Override
    public int compareTo(Fruit that) {
        return COMPARATOR.compare(this, that);
    }
}