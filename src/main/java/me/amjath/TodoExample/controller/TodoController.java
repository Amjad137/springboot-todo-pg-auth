package me.amjath.TodoExample.controller;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import me.amjath.TodoExample.service.TodoService;
import me.amjath.TodoExample.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todo")
@Slf4j
public class TodoController {
@Autowired
private TodoService todoService;

    @PostMapping("/")
    ResponseEntity<Todo> createTodo (@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo),HttpStatus.CREATED);
    }
    //Swagger Extra Details
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Todo Retrieved Successfully"),
            @ApiResponse(responseCode = "404", description = "Todo was not found")
    })
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById (@PathVariable Long id){
        try {
            Todo fetchedTodo = todoService.getTodoById(id);
            return new ResponseEntity<>(fetchedTodo,HttpStatus.OK);
        } catch (RuntimeException e) {
            log.info("getTodoById Exception");
            log.warn("getTodoById Exception - Warning");
            log.error(e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

    }

    @GetMapping("/all")
    ResponseEntity<List<Todo>> getTodos(){
            return new ResponseEntity<>(todoService.getAllTodos(), HttpStatus.OK);
    }

    @GetMapping("/all-paginated")
    ResponseEntity<Page<Todo>> getAlTodos (@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(todoService.getAllTodosPaginated(page, size), HttpStatus.OK);
    }

    @PutMapping
    ResponseEntity<Todo> updateTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteTodo(@PathVariable Long id){
        todoService.deleteTodoById(id);
    }
}
