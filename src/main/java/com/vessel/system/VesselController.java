package com.vessel.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VesselController {

	@Autowired
	private VesselService vesselservice;

	@PostMapping("/addvessel")
	public Vessel addvessel(@RequestBody Vessel vs) {

		return vesselservice.addveseel(vs);
	}

}
