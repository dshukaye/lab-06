package com.example.listycity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City city = new City("Regina", "Saskatchewan");
        City city2 = new City("Vancouver", "BC");
        cityList.add(city);
        cityList.add(city2);

        assertTrue(cityList.hasCity(city));
        assertTrue(cityList.hasCity(city2));
    }

    @Test
    void testDeleteCity() {
        CityList cityList = mockCityList();
        City city = new City("Regina", "Saskatchewan");
        City city2 = new City("Vancouver", "BC");
        cityList.add(city);
        cityList.add(city2);

        assertTrue(cityList.hasCity(city));
        assertTrue(cityList.hasCity(city2));

        cityList.delete(city);
        cityList.delete(city2);

        assertFalse(cityList.hasCity(city));
        assertFalse(cityList.hasCity(city2));

        City city3 = new City("Toronto", "ON");
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city3);
        });
    }

    @Test
    void testCount() {
        CityList cityList = mockCityList();
        City city = new City("Regina", "Saskatchewan");
        City city2 = new City("Vancouver", "BC");
        City city3 = new City("Toronto", "ON");
        cityList.add(city);
        cityList.add(city2);
        cityList.add(city3);
        assertEquals(4, cityList.countCities());

        cityList.delete(city3);
        assertEquals(3, cityList.countCities());
    }
}