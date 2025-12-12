package com.onana.patientapp.web;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.ui.Model;

import com.onana.patientapp.entities.Patient;
import com.onana.patientapp.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller//5) cree le controller PatientController qui gerera les requetes HTTP pour la vue patients.html
@AllArgsConstructor //6) cree le constructeur avec tous les attributs de la classe PatientController
public class PatientController {
    //7) injecter le repository PatientRepository dans le controller PatientController
    private PatientRepository patientRepository;
    @GetMapping("/index")//8) cree la methode index qui gerera la requete HTTP GET pour la vue patients.html
    // retourner la vue
    public String index( Model model ,// pour utiliser le model ont utilise un objet de type Model
                        @RequestParam(name = "page", defaultValue = "0") int page ,//9) ajouter le parametre page qui represente la page courante
                         //request param cest une annotation qui permet de recuperer les parametres de la requete HTTP
                         //10) ajouter le parametre size qui represente le nombre de patients par page
                        @RequestParam(name = "size", defaultValue = "5") int size,
                        //11) ajouter le parametre keyword qui represente le mot clef de la recherche
                        @RequestParam(name = "keyword", defaultValue = "") String keyword) {
        //List <Patient> listPatients = patientRepository.findAll();
        Page<Patient> pagePatients = patientRepository.findByNameContainsIgnoreCaseOrSurnameContainsIgnoreCase(keyword, keyword, PageRequest.of(page,size));
        //pour stocker dans le model ont utilise la methode addAttribute
        // qui prend deux parametres le nom de l'attribut et la valeur de l'attribut
        // ici on stocke la liste des patients dans l'attribut listPatients
        // et on stocke le nombre total de pages dans l'attribut pages
        // et on stocke la page courante dans l'attribut currentPage
        // et on stocke le mot clef dans l'attribut keyword

        model.addAttribute("listPatients", pagePatients.getContent());
        model.addAttribute("pages",  new int[pagePatients.getTotalPages()]);
        model.addAttribute("currentPage", page);
        model.addAttribute("keyword", keyword);
        return "patients";

    }
     @GetMapping("/deletePatient")// id
    public String deletePatient(@RequestParam(name = "id") Long id, String keyword,int page) {
        patientRepository.deleteById(id);
         return "redirect:/index?page="+page+"&keyword="+keyword;
    }


}
