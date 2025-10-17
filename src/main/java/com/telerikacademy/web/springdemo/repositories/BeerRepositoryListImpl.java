package com.telerikacademy.web.springdemo.repositories;

import com.telerikacademy.web.springdemo.exceptions.EntityNotFoundException;
import com.telerikacademy.web.springdemo.models.Beer;

import java.util.ArrayList;
import java.util.List;
//@Repository
public class BeerRepositoryListImpl implements BeerRepository {

    private List<Beer> beers;


    public BeerRepositoryListImpl() {
        beers = new ArrayList<>();
        beers.add(new Beer(1, "Glarus English Ale", 4.6));
        beers.add(new Beer(2, "Rhombus Porter", 5.0));
        beers.add(new Beer(3, "Corona", 2.3));
        beers.add(new Beer(4, "Heineken", 4.4));
    }

    @Override
    public List<Beer> getAll(){
        return beers;
    }

    @Override
    public Beer getById(int id){
        return beers.stream()
                .filter(beer -> beer.getId() == id)
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Beer whit id: %s already exist.", id));
    }

    @Override
    public Beer getByName(String name){
        return  beers.stream()
                .filter(beer -> beer.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Beer with name: ", "already exist.", name));
    }

    @Override
    public void create(Beer beer){
        beers.add(beer);
    }

    @Override
    public void update(Beer beer){
        Beer beerToUpdate = getById(beer.getId());
        beerToUpdate.setName(beerToUpdate.getName());
        beerToUpdate.setAbv(beerToUpdate.getAbv());
    }

    @Override
    public void delete(int id){
        Beer beerToDelete = getById(id);
        beers.remove(beerToDelete);
    }


}
