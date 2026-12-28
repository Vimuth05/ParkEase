
package com.parkease.service;

import com.parkease.exception.SpaceNotFoundException;
import com.parkease.model.Space;
import com.parkease.repository.SpaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpaceService {

    private final SpaceRepository spaceRepository;

    public SpaceService(SpaceRepository spaceRepository) {
        this.spaceRepository = spaceRepository;
    }

    // Create a parking space
    public Space saveSpace(Space space) {
        return spaceRepository.save(space);
    }

    // Get all parking spaces
    public List<Space> getAllSpaces() {
        return spaceRepository.findAll();
    }

    // Get a parking space by ID
    public Space getSpaceById(String spaceId) {
        return spaceRepository.findById(spaceId)
                .orElseThrow(() ->
                        new SpaceNotFoundException(
                                "Space not found with ID: " + spaceId));
    }

    // Update a parking space
    public Space updateSpace(String spaceId, Space updatedSpace) {
        getSpaceById(spaceId);
        updatedSpace.setSpaceId(spaceId);
        return spaceRepository.save(updatedSpace);
    }

    // Delete a parking space
    public void deleteSpace(String spaceId) {
        getSpaceById(spaceId);
        spaceRepository.deleteById(spaceId);
    }

    // Get all parking spaces belonging to a car park
    public List<Space> getSpacesByCarParkId(String carParkId) {
        return spaceRepository.findAll()
                .stream()
                .filter(space ->
                        space.getCarParkId().equals(carParkId))
                .toList();
    }
}
