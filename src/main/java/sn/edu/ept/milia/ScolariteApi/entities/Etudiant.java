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
            description = "Identifiant de l'étudiant doit etre unique",
            example = "5"
    )

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(
            description = "le nom de l'etudiant (obligatoire)",
            example = "Ba"
    )
    private String nom;

    @Schema(
            description = "le prenom de l'etudiant (obligatoire)",
            example = "Mamadou"
    )
    private String prenom;

    private String adresse;

    @Schema(
            description = "Numero de telephone de l'etudiant ou d'un de ses parents",
            example = "+221 xx xxx xx xx"
    )
    private String telephone;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Schema(description = "Email institutionnel, unique", example = "afall@ept.edu.sn")
    @Column(unique = true, nullable = false)
    private String email;

    @Schema(description = "Mot de passe (5 caractères)")
    private String password;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private  boolean IsSenegalais ;

    @Override
    public String toString() {
        return "Etudiant{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", telephone='" + telephone + '\'' +
                ", genre=" + genre +
                ", email='" + email + '\'' +
                ", dateNaissance=" + dateNaissance +
                ", dateModification=" + dateModification +
                ", IsSenegalais=" + IsSenegalais +
                '}';
    }
}
