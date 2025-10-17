package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * This returns whether a city is part of a cityList
     * @return
     * Return the sorted list
     * @param city
     * city that we are checking for
     */
    public Boolean hasCity(City city) {
        return this.cities.contains(city);
    }

    /**
     * This returns whether a city is part of a cityList
     * @param city
     * city that we are removing from list
     */
    public void delete(City city) {
        if (!cities.remove(city)) {
            throw new IllegalArgumentException();
        }
    }

    /**
     * find number of cities in CityList
     * @return
     * Return integer for how many cities in list
     */
    public int countCities(){
        return cities.size();
    }
}
