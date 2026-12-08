package sn.edu.ept.milia.ScolariteApi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Etudiant {
    @Schema(
            description = "identifiant de l'étudiant, doit etre unique",
            example = "5"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(
            description = "Le nom de l'etudiant ( obligatoire )",
            example = "Bâ"
    )
    private String nom;

    @Schema(
            description = "Le prenom de l'etudiant ( obligatoire )",
            example = "Abdoulaye"
    )
    private String prenom;

    private String adresse;

    @Schema(
            description = "Numéro de telephone de l'étudiant ou d'un de ses parents",
            example = "+221 XX XXX XX XX"
    )
    private String telephone;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private Boolean isSenegalais;

    private String motDePasse;

    private String email;

    @Override
    public String toString() {
        return "id="+id+" prenom:"+prenom+" senegalais="+isSenegalais+" genre="+genre;
    }
}
