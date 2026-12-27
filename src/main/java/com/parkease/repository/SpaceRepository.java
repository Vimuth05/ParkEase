package com.parkease.repository;

import com.parkease.model.Space;
import java.util.List;
import java.util.Optional;

public interface SpaceRepository {

    Space save(Space space);

    List<Space> findAll();

    Optional<Space> findById(String spaceId);

    void deleteById(String spaceId);
}