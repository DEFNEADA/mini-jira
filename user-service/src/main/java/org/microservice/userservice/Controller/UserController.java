package org.microservice.userservice.Controller;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.microservice.userservice.DTO.UserDto;
import org.microservice.userservice.Model.User;
import org.microservice.userservice.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping
    public List<UserDto> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public UserDto byId(@PathVariable Integer id) {
        return service.findById(id);
    }

    @GetMapping(params = "name")
    public UserDto byName(@RequestParam String name) {
        return service.findByName(name);
    }

    @PostMapping
    public UserDto create(@RequestBody UserDto userDto) {
        return service.create(userDto);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> delete(@PathVariable Integer userId){

        service.delete(userId);
        return ResponseEntity.status(200).body("kullanıcı başarıyla silindi");
    }
}