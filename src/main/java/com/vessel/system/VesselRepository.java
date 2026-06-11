package com.vessel.system;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.stereotype.Repository;
@Repository
public interface VesselRepository extends  JpaRepository<Vessel, Long>{

}
