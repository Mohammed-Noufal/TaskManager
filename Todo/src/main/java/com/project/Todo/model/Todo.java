package com.project.Todo.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "Todo")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Todo
{
   @Id
   @GeneratedValue(strategy=GenerationType.IDENTITY)
   Long id;
   @NotBlank
   @NotNull
   String title;
   String Description;
   Boolean isCompleted;

}
