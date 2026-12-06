package org.libmansys.model;

import java.util.Date;

public class DVD extends Item {
    private String director;

    public DVD(String itemName, int itemID, double itemCost, String director, Date year, String genre) {
        super(itemName, itemID, itemCost, year, genre);
        this.director = director;
    }

    @Override
    public String getMaker() {
        return director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }
}
