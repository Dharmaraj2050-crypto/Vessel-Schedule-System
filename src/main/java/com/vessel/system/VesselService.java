package com.vessel.system;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VesselService {
	@Autowired
	private VesselRepository vesselrepo;
	
	public Vessel addveseel(Vessel vessel) {
		return vesselrepo.save(vessel);
	}

   
    
}