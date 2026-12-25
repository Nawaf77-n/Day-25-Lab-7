package com.example.day25lab7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Courses {

    @Pattern(regexp = "^[0-9]*$", message = "Must only contains numbers")
    @NotBlank(message = "id cannot be empty")
    private String id;
    @NotBlank(message = "Name cannot be empty")
    private String name;
    @NotNull(message = "Period cannot empty")
    @Min(value = 1, message = "Period should be at least 1 week")
    private int period;
    @JsonFormat(pattern = "dd-MM-yyyy")
    @PastOrPresent
    private LocalDate startDate;
    @JsonFormat(pattern = "dd-MM-yyyy")
    @Future
    private LocalDate endDate;
}
