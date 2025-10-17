package com.example.listycity;

/**
 * This is a class that defines a City.
 */

public class City implements Comparable{
    private String city;
    private String province;

    /**
     * compare two cities
     * @param city
     * name of city
     * @param province
     * name of cities province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * getter city
     * @return
     * return city name string
     */
    String getCityName(){
        return this.city;
    }

    /**
     * getter province
     * @return
     * return string for province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * compare two cities
     * @return
     * Return int for the city name differences
     * @param o
     * city that we are checking for
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    /**
     * check if cities are equal
     * @return
     * Return whether the cities are equal
     * @param o
     * city that we are checking for
     */
    @Override
    public boolean equals(Object o) {
        if (o instanceof City) {
            City city = (City) o;
            return this.city.equals(city.getCityName());
        }
        return false;
    }

    /**
     * For finding hashcode of city
     * @return
     * Return the cities hashcode
     */
    @Override
    public int hashCode() {
        return this.city.hashCode();
    }
}
