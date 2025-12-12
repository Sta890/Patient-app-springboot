package com.onana.patientapp.entities;
// cree une entite patient qui represente la table PATIENT dans la base de donnees
// chaque attribut represente une colonne dans la table PATIENT
//
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
@Entity //2) cree la table PATIENT dans la base de donnees
@Table(name = "PATIENT") //3) cree les colonnes id,name,surname,birthDate,sick,score dans la table PATIENT
@AllArgsConstructor @NoArgsConstructor @Getter//4) cree les constructeurs,getters,setters,toString,equalsAndHashCode,Builder pour la classe Patient
@Setter @ToString @EqualsAndHashCode @Builder
public class Patient {
    // cree une colonne id dans la table PATIENT qui represente la clé primaire de la table
    // et utilise la strategie GenerationType.IDENTITY pour générer la valeur de la clé primaire

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id; //1) cree les colonnes id,name,surname,birthDate,sick,score dans la table PATIENT
     private String name;
     private String surname;
     private Date birthDate;
     private boolean sick;
     private int score;

}
