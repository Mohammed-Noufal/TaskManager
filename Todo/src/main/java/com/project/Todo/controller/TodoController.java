package com.project.Todo.controller;


import com.project.Todo.model.Todo;
import com.project.Todo.service.TodoService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/api/v1/todo")
@Slf4j
public class TodoController
{

    @Autowired
    private TodoService todoser; // without autowired it is null


    @GetMapping()
    public ResponseEntity<List<Todo>> getTodos()
    {
        return new ResponseEntity<List<Todo>>(todoser.getTodos(),HttpStatus.OK);
    }

    @GetMapping("/test")
    public String test()
    {
        return "API  working...";
    }

    @ApiResponses(value =
            {
                    @ApiResponse(responseCode = "200",description = "Todo retrived successfully"),
                    @ApiResponse(responseCode = "404",description = "Todo was not found")
            })
    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable long id)
    {
        try
        {
            Todo createdTodo = todoser.getTodoById(id);
            return new ResponseEntity<>(createdTodo, HttpStatus.OK);
        }
        catch (RuntimeException e)
        {
            log.info("Error");
            log.warn("");
            log.error("",e);
            return ResponseEntity.notFound().build(); //(null,HttpStatus.NOTFOUND)->null refers two objs so error occurs
        }
    }

    @GetMapping("/pages")
    public ResponseEntity<Page<Todo>> getTodosByPages(@RequestParam int pages,@RequestParam int sizes)
    {
        return new ResponseEntity<>(todoser.getAllTodosPages(pages,sizes),HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<Todo> createUser(@RequestBody Todo todo)
    {
       return new ResponseEntity<>(todoser.createTodo(todo), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Todo> updateTodoById(@RequestBody  Todo todo)
    {
        return new ResponseEntity<>(todoser.updateTodo(todo),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id)
    {
        todoser.deleteTodoById(id);
    }

    @DeleteMapping("")
    public void deleteAll(@RequestBody Todo todo)
    {
        todoser.deleteTodo(todo);
    }

}
