package com.example.todo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class todoController
{
    private static List<Todo>  todos;
    public todoController()
    {
        todos = new ArrayList<>();
        todos.add(new Todo(1,11,"todo 1",true));
        todos.add(new Todo(2,12,"todo 2",false));


    }

    @GetMapping("/todos")
    public List<Todo> getTodoList()
    {
        return todos;

    }

    @PostMapping("/todos")
    public Todo CreateTodo(@RequestBody Todo newTodo)
    {
        todos.add(newTodo);
        return newTodo;
    }

    @GetMapping("/todos/{todoId}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long todoId) {
        for (Todo todo : todos) {
            if (todo.getId() == todoId) {
                return ResponseEntity.ok(todo);
            }
        }
        return ResponseEntity.notFound().build();
    }


}
