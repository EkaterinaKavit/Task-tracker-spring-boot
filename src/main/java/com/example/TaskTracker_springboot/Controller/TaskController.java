package com.example.TaskTracker_springboot.Controller;
import com.example.TaskTracker_springboot.model.Task;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final ConcurrentHashMap<Long,Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong idGenertor = new AtomicLong(1);

    @GetMapping
    public List<Task> getAllTasks(){
        return new ArrayList<>(tasks.values());
    }

    @PostMapping
    public Task createTask(@RequestBody Task task){
        long id = idGenertor.getAndIncrement();
        task.setId(id);
        if (task.getCreatedAt()==null){
            task.setCreatedAt(java.time.LocalDateTime.now());
        }
        tasks.put(id,task);
        return task;
    }

    @PutMapping("/{id}/done")
    public Task markAsDone(@PathVariable Long id){
        Task task = tasks.get(id);
        if (task==null){
            throw new RuntimeException("Задача не найдена");

        }
        task.setCompleted(true);
        return task;
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){

        Task task=tasks.remove(id);
        if (task==null){
            throw new RuntimeException("Задача не найдена");
        }

    }
    @GetMapping("/search")
    public List<Task> searchTasks(@RequestParam("query") String query) {
        List<Task> result = new ArrayList<>();
        for (Task task:tasks.values()){
            if (task.getDescription().toLowerCase().contains(query.toLowerCase())){
                result.add(task);
            }
        }
        return result;

    }


}
