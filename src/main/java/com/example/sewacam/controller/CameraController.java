package com.example.sewacam.controller;

import com.example.sewacam.dto.CameraDto;
import com.example.sewacam.model.Camera;
import com.example.sewacam.model.Category;
import com.example.sewacam.model.User;
import com.example.sewacam.repository.CameraRepository;
import com.example.sewacam.repository.CategoryRepository;
import com.example.sewacam.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cameras")
public class CameraController {

    @Autowired
    private CameraRepository cameraRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping
    public List<Camera> getAllCameras() {
        return cameraRepository.findAll();
    }

    @GetMapping("/category/{categoryId}")
    public List<Camera> getCamerasByCategory(@PathVariable Integer categoryId) {
        return cameraRepository.findByCategoryId(categoryId);
    }

    @PostMapping
    public ResponseEntity<?> addCamera(@RequestBody CameraDto cameraDto) {
        // Find owner and category by ID from their respective repositories
        Optional<User> ownerOptional = userRepository.findById(cameraDto.getOwnerId());
        Optional<Category> categoryOptional = categoryRepository.findById(cameraDto.getCategoryId());

        // Check if owner and category exist in the database
        if (ownerOptional.isEmpty()) {
            return new ResponseEntity<>("Owner with ID " + cameraDto.getOwnerId() + " not found.",
                    HttpStatus.BAD_REQUEST);
        }
        if (categoryOptional.isEmpty()) {
            return new ResponseEntity<>("Category with ID " + cameraDto.getCategoryId() + " not found.",
                    HttpStatus.BAD_REQUEST);
        }

        // Create a new Camera entity from the DTO
        Camera newCamera = new Camera();
        newCamera.setOwner(ownerOptional.get());
        newCamera.setCategory(categoryOptional.get());
        newCamera.setName(cameraDto.getName());
        newCamera.setDescription(cameraDto.getDescription());
        newCamera.setPricePerDay(cameraDto.getPricePerDay());
        newCamera.setImageUrl(cameraDto.getImageUrl());
        newCamera.setLocation(cameraDto.getLocation());
        newCamera.setIsAvailable(true);

        // Save the new camera to the database
        Camera savedCamera = cameraRepository.save(newCamera);
        return new ResponseEntity<>(savedCamera, HttpStatus.CREATED);
    }
}