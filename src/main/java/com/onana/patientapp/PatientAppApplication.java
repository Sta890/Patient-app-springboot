package com.onana.patientapp;

import com.onana.patientapp.entities.Patient;
import com.onana.patientapp.repository.PatientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class PatientAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(PatientAppApplication.class, args);
	}
	@Bean // bean commandline runner start
	public CommandLineRunner start(PatientRepository patientRepository) { //1) cree une methode commandline runner start qui prend en parametre un objet patientRepository de type PatientRepository
		return args -> {
			Patient p1 = new Patient();//2) cree un objet p1 de type Patient
			p1.setName("Anais");//3) ajouter les attributs name,surname,birthDate,sick,score pour l'objet p1 en utilisant le setter
			p1.setSurname("Siagam");
			p1.setBirthDate(new Date());
			p1.setSick(true);
			p1.setScore(80);

				Patient p2 = new Patient();
			p2.setName("Lionel");
			p2.setSurname("Tiani");
			p2.setBirthDate(new Date());
			p2.setSick(false);
			p2.setScore(70);

			Patient p3 = Patient.builder()
					.name("Leonce")
					.surname("Onana")
					.birthDate(new Date())
					.sick(true)
					.score(90)
					.build();
			patientRepository.save(p1);//4) ajouter l'objet p1 dans la base de donnees en utilisant la methode save de l'objet patientRepository
			patientRepository.save(p2);//5) ajouter l'objet p2 dans la base de donnees en utilisant la methode save de l'objet patientRepository
			patientRepository.save(p3);//6) ajouter l'objet p3 dans la base de donnees en utilisant la methode save de l'objet patientRepository
			patientRepository.findAll().forEach(System.out::println);//7) afficher tous les objets de type Patient dans la base de donnees en utilisant la methode findAll de l'objet patientRepository
		};
	}
}


