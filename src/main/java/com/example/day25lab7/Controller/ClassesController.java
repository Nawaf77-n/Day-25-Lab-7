package com.example.day25lab7.Controller;

import com.example.day25lab7.API.ApiResponse;
import com.example.day25lab7.Model.Classes;
import com.example.day25lab7.Service.ClassesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/classes")
@RequiredArgsConstructor
public class ClassesController {

    private final ClassesService classesService;

    @GetMapping("/get")
    public ResponseEntity<?> getClasses() {

        ArrayList<Classes> classes = classesService.getClasses();

        if (classes.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("List is empty"));
        }

        return ResponseEntity.status(200).body(classes);

    }

    @PostMapping("/add")
    public ResponseEntity<?> addClass (@RequestBody @Valid Classes classes, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();

            return ResponseEntity.status(400).body(message);
        }

        classesService.addClass(classes);

        return ResponseEntity.status(200).body(new ApiResponse("Class added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateClass (@RequestBody @Valid Classes classes, @PathVariable String id, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = classesService.updateClass(classes, id);

        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Class updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Class not found "));
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteClass (@PathVariable String id) {
        boolean isDeleted = classesService.deleteClass(id);

        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Class deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Class not found"));
    }

    @GetMapping("/get/occupied/{status}")
    public ResponseEntity<?> getClassOccupied (@PathVariable String status) {

        if (!status.equalsIgnoreCase("on") && !status.equalsIgnoreCase("off")) {
            return ResponseEntity.status(400).body(new ApiResponse("Enter between 'on' or 'off'"));
        }

        return ResponseEntity.status(200).body(classesService.getClassOccupied(status));
    }


}
