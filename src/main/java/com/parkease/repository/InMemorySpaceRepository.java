package com.parkease.repository;

import com.parkease.model.Space;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class InMemorySpaceRepository implements SpaceRepository {

    private final Map<String, Space> spaces = new HashMap<>();

    @Override
    public Space save(Space space) {
        spaces.put(space.getSpaceId(), space);
        return space;
    }

    @Override
    public List<Space> findAll() {
        return new ArrayList<>(spaces.values());
    }

    @Override
    public Optional<Space> findById(String spaceId) {
        return Optional.ofNullable(spaces.get(spaceId));
    }

    @Override
    public void deleteById(String spaceId) {
        spaces.remove(spaceId);
    }

    @Override
    public List<Space> findByCarParkId(String carParkId) {
        return spaces.values().stream()
                .filter(space -> space.getCarParkId().equals(carParkId))
                .collect(Collectors.toList());
    }
}