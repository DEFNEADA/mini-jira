package org.microservice.userservice.Repository;

import org.microservice.userservice.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface  UserRepository extends JpaRepository<User,Integer> {

    public Optional<User> findByName(String Name);
}
