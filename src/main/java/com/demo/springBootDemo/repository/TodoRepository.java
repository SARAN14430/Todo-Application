package com.demo.springBootDemo.repository;


import com.demo.springBootDemo.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo,Long> {


}
