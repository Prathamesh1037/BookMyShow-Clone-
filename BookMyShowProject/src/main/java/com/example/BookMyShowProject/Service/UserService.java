package com.example.BookMyShowProject.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookMyShowProject.Dto.TheaterDto;
import com.example.BookMyShowProject.Dto.UserDto;
import com.example.BookMyShowProject.Exceptions.ResourceNotFoundException;
import com.example.BookMyShowProject.Model.Theater;
import com.example.BookMyShowProject.Model.User;
import com.example.BookMyShowProject.Repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserDto createUser(UserDto userDto)
    {
        User user=mapToEntity(userDto);
        User savedUser=userRepository.save(user);
        return mapToDto(savedUser);
    }

    public UserDto getUserById(Long id)
    {
        User user=userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Use not found with id: "+id));
        return mapToDto(user);
    }

    public List<UserDto> getAllUsers()
    {
        List<User> users=userRepository.findAll();
        return users.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public UserDto updateTheater(Long id,UserDto userDto )
    {
        User user = userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Movie not found with id : "+id));
        user.setId( userDto .getId());
        user.setName( userDto . getName() );
        user.setEmail(userDto .getEmail() );
        user.setPhoneNumber( userDto . getPhoneNumber());
        
        
        User updatedUser = userRepository.save(user);
        return mapToDto(updatedUser);
    }
    
    public void deleteUser(Long id)
    {
        User user=userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Theater not founds with id : "));
        userRepository.delete(user);
    }

    private User mapToEntity(UserDto userDto) {
        User user=new User();
        user.setEmail(userDto.getEmail());
        user.setName(userDto.getName());
        user.setPhoneNumber(userDto.getPhoneNumber());
        return  user;
    }

    private UserDto mapToDto(User user)
    {
        UserDto userDto=new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setPhoneNumber(user.getPhoneNumber());
        return userDto;

    }

	}