package me.amjath.TodoExample.repository;

import me.amjath.TodoExample.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface TodoRepository extends JpaRepository<Todo, Long> {

}
