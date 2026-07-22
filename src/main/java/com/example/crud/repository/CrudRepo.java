package com.example.crud.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.crud.entity.User;

@Repository
public interface CrudRepo extends JpaRepository<User,Long> {

}
