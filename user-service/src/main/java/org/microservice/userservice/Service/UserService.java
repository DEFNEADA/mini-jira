package org.microservice.userservice.Service;


import lombok.RequiredArgsConstructor;
import org.microservice.userservice.Client.TaskClient;
import org.microservice.userservice.Converter.UserConverter;
import org.microservice.userservice.DTO.UserDto;
import org.microservice.userservice.Model.User;
import org.microservice.userservice.Repository.UserRepository;
import org.microservice.userservice.notFoundException;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    private final TaskClient taskClient;


    public List<UserDto> findAll() {
        return repository.findAll().stream().map(UserConverter::toDto).toList();
    }


    public UserDto findById(Integer id) {

        User user = repository.findById(id)
                .orElseThrow(() -> new notFoundException("User not found: id=" + id));

        return UserConverter.toDto(user);
    }

    public UserDto create(UserDto userDto) {

        User newUser=UserConverter.toEntity(userDto);

        User responseUser= repository.save(newUser);

        return UserConverter.toDto(responseUser);
    }

    public UserDto findByName(String name) {

        User user = repository.findByName(name)
                .orElseThrow(() -> new notFoundException("User not found: name=" + name));

        return UserConverter.toDto(user);

    }

    public void delete(Integer userId){
        Boolean isRemoved = taskClient.removeUserFromTasks(userId).getBody();
        repository.deleteById(userId);
    }
}