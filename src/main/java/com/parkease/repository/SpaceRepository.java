package com.parkease.repository;

import com.parkease.model.Space;
import java.util.List;

public interface SpaceRepository extends CrudStore<String, Space> {

    List<Space> findByCarParkId(String carParkId);
}