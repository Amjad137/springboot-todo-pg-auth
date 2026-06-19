package me.amjath.TodoExample.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue
    Long id;
    @NotNull
    @NotBlank
    //Swagger
    @Schema(name="title", example = "Complete SpringBoot")
    String title;
    @NotBlank
    @Size(min=5, max = 100)
    @Pattern(regexp="^[a-z]{1,20}$")
    String description;
    Boolean isCompleted;
    @Email
    String email;
}
