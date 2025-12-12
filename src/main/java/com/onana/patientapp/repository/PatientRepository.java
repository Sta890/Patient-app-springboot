package com.onana.patientapp.repository;

import com.onana.patientapp.entities.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {//1) cree une interface PatientRepository qui herite de JpaRepository<Patient, Long>
    //2) ajouter une methode findByName qui retourne une liste de patients par nom de famille
    //List<Patient> findByLastName(String Name);
    Page<Patient> findByNameContainsIgnoreCaseOrSurnameContainsIgnoreCase(String name, String surname, Pageable pageable);//3) ajouter une methode findByNameContainsIgnoreCaseOrSurnameContainsIgnoreCase qui retourne une page de patients par nom ou par prenom
}
