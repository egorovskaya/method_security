package ru.netology.ToDoList;

import jakarta.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class RestControllerList {
    List<Task> listTask = new ArrayList<>();

    @Secured("ROLE_READ")
    @GetMapping("/read")
    public String onlyRead() {
        return "Read";
    }

    @RolesAllowed({"ROLE_WRITE"})
    @GetMapping("/write")
    public String onlyWrite() {
        return "Write";
    }

    @PreAuthorize("hasRole('WRITE') or hasRole('DELETE')")
    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }

    @PreAuthorize("#username == authentication.principal.username")
    public String greetingUser(String username) {
        return "Hello, " + username;
    }

    @GetMapping("/all")
    public List<Task> all() {
        return listTask.stream().toList();
    }

    @GetMapping("/first")
    public Task getFirstTask() {
        return listTask.get(0);
    }


    @PostMapping
    public Task add(@RequestBody Task task) {
        listTask.add(new Task(task.getID(), task.getTitle(), task.getIsCompleted(), task.getCreatedAt()));
        return task;
    }

    @PutMapping("/{id}")
    public void editById(@PathVariable int id, @RequestBody Task task) {
        Optional<Task> optionalTask = listTask.stream()
                .filter(t -> t.getID() == id)
                .findFirst();


        Task updatingTask = optionalTask.get();

        updatingTask.setId(task.getID());
        updatingTask.setTitle(task.getTitle());
        updatingTask.setCompleted(task.getIsCompleted());
        updatingTask.setCreatedAt(task.getCreatedAt());
    }

    @DeleteMapping("/{id}")
    public void removeById(@PathVariable int id) {
        listTask.removeIf(task -> task.getID() == id);
    }
}
