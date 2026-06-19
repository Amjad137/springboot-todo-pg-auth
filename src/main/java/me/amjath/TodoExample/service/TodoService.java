package me.amjath.TodoExample.service;

import me.amjath.TodoExample.models.Todo;
import me.amjath.TodoExample.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo createTodo (Todo todo){
        return todoRepository.save(todo);
    }

    public Todo getTodoById (Long id){
        return todoRepository.findById(id).orElseThrow(()->new RuntimeException("Todo not found"));
    }

    public List<Todo> getAllTodos (){
        return todoRepository.findAll();
    }

    public Page<Todo> getAllTodosPaginated (int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        return todoRepository.findAll(pageable);
    }

    public Todo updateTodo (Todo todo){
        return todoRepository.save(todo);
    }

    public void deleteTodoById (Long id){
        todoRepository.deleteById(id);
    }
}
