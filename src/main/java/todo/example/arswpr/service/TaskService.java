package todo.example.arswpr.service;

import org.springframework.stereotype.Service;
import todo.example.arswpr.dtos.TaskDTO;
import todo.example.arswpr.entity.Task;
import todo.example.arswpr.repository.TaskRepository;

import java.util.List;

@Service
public class TaskService{
    TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task save(Task task){
        return repository.save(task);
    }

    public List<Task> findAll(){
        return repository.findAll();
    }

    public Task findById(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("ID no encontrado"));
    }
    public TaskDTO updateTask(Long id, TaskDTO updatedTask){
        Task task = this.findById(id);
        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setCompleted(updatedTask.isCompleted());

        repository.save(task);
        return this.mapToDTO(task);
    }
    public TaskDTO mapToDTO(Task task) {
        TaskDTO dto = new TaskDTO();
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setCompleted(task.isCompleted());
        return dto;
    }

    public void deleteTask(Long id){
        Task task = this.findById(id);
        this.repository.delete(task);
    }
}
