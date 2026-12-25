package com.example.day25lab7.Model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Classes {

    @Pattern(regexp = "^[0-9]*$", message = "id must only contains numbers")
    @NotBlank(message = "Class id cannot be empty")
    private String id;
    @NotBlank(message = "Class name cannot be empty")
    private String name;
    @NotNull(message = "Capacity cannot be 0")
    @Max(value = 30, message = "Capacity reached its maximum!")
    private int capacity;
    private boolean isOccupied;
}
