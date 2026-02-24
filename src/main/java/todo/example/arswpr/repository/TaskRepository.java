package todo.example.arswpr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import todo.example.arswpr.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
}