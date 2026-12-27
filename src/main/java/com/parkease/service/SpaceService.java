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

    public Space saveSpace(Space space) {
        return spaceRepository.save(space);
    }

    public List<Space> getAllSpaces() {
        return spaceRepository.findAll();
    }

    public Space getSpaceById(String spaceId) {
        return spaceRepository.findById(spaceId)
                .orElseThrow(() ->
                        new SpaceNotFoundException("Space not found with ID: " + spaceId));
    }

    public Space updateSpace(String spaceId, Space updatedSpace) {
        getSpaceById(spaceId);
        updatedSpace.setSpaceId(spaceId);
        return spaceRepository.save(updatedSpace);
    }

    public void deleteSpace(String spaceId) {
        getSpaceById(spaceId);
        spaceRepository.deleteById(spaceId);
    }
}