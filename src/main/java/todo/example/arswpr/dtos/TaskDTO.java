package todo.example.arswpr.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import todo.example.arswpr.entity.Task;

@Getter
@Setter
public class TaskDTO {

    @NotBlank(message = "El título no puede estar vacío")
    @Size(max = 100, message = "El título no puede superar 100 caracteres")
    private String title;

    @Size(max = 300, message = "La descripción no puede superar 300 caracteres")
    private String description;

    private boolean completed;


}