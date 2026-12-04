package org.libmansys.model;

import java.util.Date;

public class CD extends Item {
    private String artist;

    public CD(String itemName, int itemID, double itemCost, String artist, Date year, String genre) {
        super(itemName, itemID, itemCost, year, genre);
        this.artist = artist;
    }

    @Override
    public String getMaker() {
        return artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
}
