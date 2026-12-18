package com.example.bsx.model;

public class Country {
    private String name;
    // in millions
    private Integer population;

    public void setName(String name){
        this.name = name;
    }
    public String getName() {
        return this.name;
    }

    public void setPopulation(int population){
        this.population = population;
    }
    public Integer getPopulation() {
        return this.population;
    }
    // Country generator
    public static Country of(String name, Integer popluation) {
        Country country = new Country();
        country.setName(name);
        country.setPopulation(popluation);
        return country;
    }
}
