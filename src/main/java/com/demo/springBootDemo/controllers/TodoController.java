package com.demo.springBootDemo.controllers;


import com.demo.springBootDemo.service.TodoService;
import com.demo.springBootDemo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todo")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping
    ResponseEntity<List<Todo>> getTodoList(){
        System.out.println("GET /todos endpoint called");
        return new ResponseEntity<List<Todo>>(todoService.getTodoList(), HttpStatus.OK);
    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodos(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<Page<Todo>>(todoService.getAllTodosPage(page,size), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable long id){
        try{
            Todo getTodo = todoService.getTodoById(id);
            return new ResponseEntity<>(getTodo, HttpStatus.OK);
        } catch (RuntimeException exception){
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

//    @GetMapping("")
//    String getParamTodoId(@RequestParam long id){
//        return "Todo Param Id: "+ id;
//    }

    @PostMapping("/create")
    ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @PutMapping("/update")
    ResponseEntity<Todo> updateToById( @RequestBody Todo todo){
       return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.ACCEPTED)  ;
    }

    @DeleteMapping("/{id}")
    void deleteById(@PathVariable long id){
        todoService.deleteTodoById(id);
    }

}
