package com.doctorappointment.modulec.controller;

import com.doctorappointment.modulec.dto.DoctorProfileDTO;
import com.doctorappointment.modulec.service.DoctorProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorProfileController {

    @Autowired
    private DoctorProfileService doctorProfileService;

    @GetMapping
    public ResponseEntity<List<DoctorProfileDTO>> getAllDoctors() {
        List<DoctorProfileDTO> doctors = doctorProfileService.getAllDoctors();
        return new ResponseEntity<>(doctors, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorProfileDTO> getDoctorById(@PathVariable Long id) {
        return doctorProfileService.getDoctorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DoctorProfileDTO> createDoctor(@RequestBody DoctorProfileDTO doctorDTO) {
        try {
            DoctorProfileDTO createdDoctor = doctorProfileService.createDoctor(doctorDTO);
            return new ResponseEntity<>(createdDoctor, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorProfileDTO> updateDoctor(@PathVariable Long id, @RequestBody DoctorProfileDTO doctorDTO) {
        try {
            DoctorProfileDTO updatedDoctor = doctorProfileService.updateDoctor(id, doctorDTO);
            return new ResponseEntity<>(updatedDoctor, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorProfileService.deleteDoctor(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}