package com.example.todoapp.controller;

import com.example.todoapp.model.Status;
import com.example.todoapp.model.Todo;
import com.example.todoapp.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    // ✅ Home Page - Show All Todos
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        return "todos";
    }

    // ✅ Show Add Todo Form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "add-todo";
    }

    // ✅ Handle Add Todo (POST)
    @PostMapping("/add")
    public String addTodo(@ModelAttribute Todo todo) {
        todo.setCreatedAt(LocalDateTime.now());
        todo.setUpdatedAt(LocalDateTime.now());
        todoRepository.save(todo);
        return "redirect:/";
    }

    // ✅ Show Edit Form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Todo todo = todoRepository.findById(id).orElse(null);
        if (todo == null) {
            return "redirect:/";
        }
        model.addAttribute("todo", todo);
        return "edit-todo";
    }

    // ✅ Handle Update Todo
    @PostMapping("/update/{id}")
    public String updateTodo(@PathVariable("id") Long id, @ModelAttribute Todo updatedTodo) {
        Todo existingTodo = todoRepository.findById(id).orElse(null);
        if (existingTodo != null) {
            existingTodo.setTitle(updatedTodo.getTitle());
            existingTodo.setDescription(updatedTodo.getDescription());
            existingTodo.setStatus(updatedTodo.getStatus());
            existingTodo.setUpdatedAt(LocalDateTime.now());
            todoRepository.save(existingTodo);
        }
        return "redirect:/";
    }

    // ✅ Delete Todo
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable("id") Long id) {
        todoRepository.deleteById(id);
        return "redirect:/";
    }
}
