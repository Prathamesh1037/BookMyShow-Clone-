package com.example.BookMyShowProject.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.BookMyShowProject.Dto.MovieDto;
import com.example.BookMyShowProject.Dto.TheaterDto;
import com.example.BookMyShowProject.Exceptions.ResourceNotFoundException;
import com.example.BookMyShowProject.Model.Movie;
import com.example.BookMyShowProject.Model.Theater;
import com.example.BookMyShowProject.Repository.TheaterRepository;

@Service
public class TheaterService {

    private TheaterRepository theaterRepository;


    public TheaterDto createTheater(TheaterDto  theaterDTO)
    {
        Theater theater=mapToEntity(theaterDTO);
        Theater savedTheater = theaterRepository.save(theater);
        return mapToDto(savedTheater);
    }

    public TheaterDto getTheaterById(Long id)
    {
        Theater theater=theaterRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Theater not found with id: "+id));
        return mapToDto(theater);
    }

    public List<TheaterDto> getAllTheaters()
    {
        List<Theater> theaters=theaterRepository.findAll();
        return theaters.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<TheaterDto> getAllTheaterByCity(String city)
    {
        List<Theater> theaters=theaterRepository.findByCity(city);
        return theaters.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public TheaterDto updateTheater(Long id,TheaterDto theaterDto)
    {
        Theater theater=theaterRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie not found with id : "+id));
        theater.setId( theaterDto.getId());
        theater.setName( theaterDto. getName() );
        theater.setAddress (theaterDto.getAddress());
        theater.setCity( theaterDto.getCity());
        theater.setTotalScreens( theaterDto.getTotalScreens() );
        
        Theater updatedTheater = theaterRepository.save(theater);
        return mapToDto(updatedTheater);
    }
    public void deleteTheater(String city)
    {
        Theater theater=theaterRepository.findBycity(city)
                .orElseThrow(()->new ResourceNotFoundException("Theater not founds with id : "));
        theaterRepository.delete(theater);
    }

    private TheaterDto mapToDto(Theater theater) {
        TheaterDto theaterDto=new TheaterDto();
        theaterDto.setId(theater.getId());
        theaterDto.setName(theater.getName());
        theaterDto.setCity(theater.getCity());
        theaterDto.setAddress(theater.getAddress());
        theaterDto.setTotalScreens(theater.getTotalScreens());
        return theaterDto;
    }

    private Theater mapToEntity(TheaterDto theaterDto) {
        Theater theater=new Theater();
        theater.setName(theaterDto.getName());
        theater.setAddress(theaterDto.getAddress());
        theater.setCity(theaterDto.getCity());
        theater.setTotalScreens(theaterDto.getTotalScreens());
        return theater;
    }
}