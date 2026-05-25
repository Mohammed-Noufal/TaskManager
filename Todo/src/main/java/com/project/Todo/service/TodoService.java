package com.project.Todo.service;

import com.project.Todo.model.Todo;
import com.project.Todo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService
{
    //without manually creating instance using new spring creates(when required) and manages itself
    //the dependencies whenever the obj is bean type
    @Autowired
    private TodoRepository todorepo;

    public Todo createTodo(Todo todo)
    {
       return todorepo.save(todo);
    }
    public Todo getTodoById(long id)
    {
        return todorepo.findById(id).orElseThrow(()-> new RuntimeException("Todo not Found"));
    }
    public List<Todo> getTodos()
    {
        return todorepo.findAll();
    }

    public Page<Todo> getAllTodosPages(int pages,int size)
    {
        Pageable pageable = PageRequest.of(pages,size);
        return todorepo.findAll(pageable);
    }

    public Todo updateTodo(Todo todo)
    {
        return todorepo.save(todo);
    }
    public void deleteTodoById(Long id)
    {
        todorepo.delete(getTodoById(id));
    }

    public void deleteTodo(Todo todo)
    {
         todorepo.deleteAll();
    }

}

//dependencies classes or object required to execute another class
//IoC creation(manual) and manage(garbage) giving that work to spring