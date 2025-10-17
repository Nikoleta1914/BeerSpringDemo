package com.telerikacademy.web.springdemo.services;

import com.telerikacademy.web.springdemo.exceptions.DuplicateEntityException;
import com.telerikacademy.web.springdemo.exceptions.EntityNotFoundException;
import com.telerikacademy.web.springdemo.exceptions.UnauthorizedOperationException;
import com.telerikacademy.web.springdemo.models.Beer;
import com.telerikacademy.web.springdemo.models.BeerDto;
import com.telerikacademy.web.springdemo.repositories.BeerRepository;
import org.hibernate.action.internal.EntityActionVetoException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static com.telerikacademy.web.springdemo.Helpers.createMockBeer;
import static com.telerikacademy.web.springdemo.Helpers.createMockUser;

@ExtendWith(MockitoExtension.class)
public class BeerServiceTests {

    @Mock
    BeerRepository mockRepository;
    @Spy
    ModelMapper modelMapper;

    @InjectMocks
    BeerServiceImpl service;

    @Test
    public void getById_Should_ReturnBeer_When_MatchExists(){

        //Arrange

       // BeerRepository mockRepository = Mockito.mock(BeerRepository.class);
       // BeerService service = new BeerServiceImpl(mockRepository);

        Mockito.when(mockRepository.getById(2))
                .thenReturn(new Beer(2, "MockBeerName", 1.3));

        //Act
        Beer result = service.getById(2);

        //Assert
        Assertions.assertEquals(2, result.getId());
        Assertions.assertEquals("MockBeerName", result.getName());
        Assertions.assertEquals(1.3, result.getAbv());

    }

    @Test
    public void create_Should_ThrowException_When_BeerWithSameNameExists(){

        //Arrange

        var mockBeer = createMockBeer();

        Mockito.when(mockRepository.getByName(mockBeer.getName()))
                .thenReturn(mockBeer);

        //Act, Assert

        Assertions.assertThrows(DuplicateEntityException.class, () ->
                service.create(mockBeer));
    }

    @Test
    public void getAll_Should_ReturnDtoBeerList(){
        //Arrange
        Beer beer1 = new Beer(1,"MockBeerName1",0.0);
        Beer beer2 = new Beer(2,"MockBeerName2",4.5);
        List<Beer> beers = new ArrayList<>();
        beers.add(beer1);
        beers.add(beer2);

        Mockito.when(mockRepository.getAll()).thenReturn(beers);
        //Act
       List<BeerDto> beerDtoList = service.getAll();
        //Assert
        Assertions.assertEquals(beerDtoList.size(), beers.size());
    }

    @Test
    void getAll_Should_ThrowRuntimeException_When_RepositoryFails() {
        // Arrange
        Mockito.when(mockRepository.getAll())
                .thenThrow(new RuntimeException("Database failure"));

        // Act & Assert
        RuntimeException exception = Assertions.assertThrows(
                RuntimeException.class,
                () -> service.getAll()
        );

        Assertions.assertTrue(exception.getMessage().contains("Database failure"));
    }


    /*@Test
    public void create_Should_CallRepository_When_BeerWithSameNameExists(){

        //Arrange
        var mockBeer = createMockBeer();

        Mockito.when(mockRepository.getByName(mockBeer.getName()))
                .thenThrow(new EntityNotFoundException("Beer", "name", mockBeer.getName()));

                //Act Assert
        Mockito.verify(mockRepository, Mockito.times(1))
                .create(Mockito.any(Beer.class));
    }

    @Test
    public void update_Should_ThrowException_When_UserIsNotCreatorOrAdmin(){

        //Arrange
        var mockBeer = createMockBeer();
        var mockUser  = createMockUser();
        mockUser.setUsername("MockUser2");
        mockBeer.setCreateBy(mockUser);

        Mockito.when(mockRepository.getById(Mockito.anyInt()))
                .thenReturn(mockBeer);

        //Act, Assert
        Assertions.assertThrows(UnauthorizedOperationException.class, () ->
                service.update(mockBeer,createMockUser()));
    }

    @Test
    public void update_Should_ThrowException_When_BeerNameIsTaken(){
        var mockBeer = createMockBeer();
        var anotherMockBeer = createMockBeer();
        anotherMockBeer.setId(2);

        Mockito.when(mockRepository.getById(Mockito.anyInt()))
                        .thenReturn(mockBeer);


        Mockito.when(mockRepository.getByName(Mockito.anyString()))
                .thenReturn(anotherMockBeer);

        Assertions.assertThrows(DuplicateEntityException.class,
                () -> service.update(mockBeer, createMockUser()));
    }*/


}
