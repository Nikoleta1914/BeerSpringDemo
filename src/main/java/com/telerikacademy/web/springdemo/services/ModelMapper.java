package com.telerikacademy.web.springdemo.services;

import com.telerikacademy.web.springdemo.models.Beer;
import com.telerikacademy.web.springdemo.models.BeerDto;
import com.telerikacademy.web.springdemo.models.User;
import com.telerikacademy.web.springdemo.models.UserDto;
import com.telerikacademy.web.springdemo.repositories.BeerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ModelMapper {

    private BeerRepository beerRepository;

    public ModelMapper() {
    }

    @Autowired
    public ModelMapper(BeerRepository beerRepository) {
        this.beerRepository = beerRepository;
    }

    public Beer fromDto(BeerDto beerDto) {
        Beer beer = new Beer();
        dtoToObject(beerDto, beer);
        return beer;
    }

    public Beer fromDto(BeerDto beerDto, int id){
        Beer beer = beerRepository.getById(id);
        dtoToObject(beerDto, beer);
        return beer;
    }

    public List<BeerDto> toDtoList(List<Beer> beers) {
        List<BeerDto> beerDtos = new ArrayList<>();
        for(Beer beer : beers){
            BeerDto beerDto = new BeerDto();
            beerDto.setName(beer.getName());
            beerDto.setAbv(beer.getAbv());
            beerDtos.add(beerDto);
        }

        return beerDtos;
    }

    private void dtoToObject(BeerDto beerDto, Beer beer) {
        beer.setName(beerDto.getName());
        beer.setAbv(beerDto.getAbv());
    }

    public List<UserDto> toUserDtoList(List<User> users) {
        List<UserDto> userDtos = new ArrayList<>();
        for(User user : users){
            UserDto userDto = new UserDto();
            userDto.setFirstName(user.getFirstName());
            userDto.setLastName(user.getLastName());
            userDto.setEmail(user.getEmail());
            userDto.setPassword(user.getPassword());
            userDto.setUsername(user.getUsername());
            userDto.setId(user.getId());
            userDto.setAdmin(user.isAdmin());

            userDtos.add(userDto);
        }

        return userDtos;
    }

}
