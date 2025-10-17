package com.telerikacademy.web.springdemo.services;

import com.telerikacademy.web.springdemo.exceptions.DuplicateEntityException;
import com.telerikacademy.web.springdemo.exceptions.EntityNotFoundException;
import com.telerikacademy.web.springdemo.exceptions.UnauthorizedOperationException;
import com.telerikacademy.web.springdemo.models.Beer;
import com.telerikacademy.web.springdemo.models.BeerDto;
import com.telerikacademy.web.springdemo.models.User;
import com.telerikacademy.web.springdemo.repositories.BeerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BeerServiceImpl implements BeerService{

    private BeerRepository repository;
    private ModelMapper mapper;


    @Autowired
    public BeerServiceImpl(BeerRepository repository, ModelMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<BeerDto> getAll() {
        List<Beer> beers = repository.getAll();
        return mapper.toDtoList(beers);
    }

    @Override
    public Beer getById(int id){
        return repository.getById(id);
    }

    @Override
    public Beer getByName(String name) {
        return  repository.getByName(name);
    }

    @Override
    public void create(Beer beer){

        boolean duplicateExist = true;

        try {
            repository.getByName(beer.getName());
        } catch (EntityNotFoundException e){
            duplicateExist = false;
        }

        if (duplicateExist){
            throw new DuplicateEntityException("Beer", "name", beer.getName());
        }
        repository.create(beer);

    }

    @Override
    public void update(Beer beer){

        boolean duplicateExist = true;

        try {
            Beer existingBeer = repository.getByName(beer.getName());
            if (existingBeer.getId() == beer.getId()){
                duplicateExist = false;
            }
        }catch (EntityNotFoundException e ){
            duplicateExist = false;
        }

        if (duplicateExist){
            throw  new DuplicateEntityException("Beer", "name", beer.getName());
        }
        repository.update(beer);
    }

    @Override
    public void delete(int id, User user){
        if (!user.isAdmin()){
            throw new UnauthorizedOperationException("Only admins can delete beer.");
        }
        repository.delete(id);
    }

    public void update(Beer mockBeer, User mockUser) {
    }
}
