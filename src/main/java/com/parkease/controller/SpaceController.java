package com.parkease.controller;

import com.parkease.model.Space;
import com.parkease.service.SpaceService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/spaces")
public class SpaceController {

    private final SpaceService spaceService;

    public SpaceController(SpaceService spaceService) {
        this.spaceService = spaceService;
    }

    @Operation(summary = "Create a new parking space")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Space createSpace(@Valid @RequestBody Space space) {
        return spaceService.saveSpace(space);
    }

    @Operation(summary = "Get all parking spaces")
    @GetMapping
    public List<Space> getAllSpaces() {
        return spaceService.getAllSpaces();
    }

    @Operation(summary = "Get a parking space by ID")
    @GetMapping("/{id}")
    public Space getSpaceById(@PathVariable String id) {
        return spaceService.getSpaceById(id);
    }

    @Operation(summary = "Update a parking space")
    @PutMapping("/{id}")
    public Space updateSpace(@PathVariable String id,
                             @Valid @RequestBody Space space) {
        return spaceService.updateSpace(id, space);
    }

    @Operation(summary = "Delete a parking space")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSpace(@PathVariable String id) {
        spaceService.deleteSpace(id);
    }
}