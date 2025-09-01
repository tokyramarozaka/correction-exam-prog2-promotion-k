package sujet1;

import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@EqualsAndHashCode
public abstract class Utilisateur {
    private final String id;
    private final String nom;
    private final String prenom;
    private final String email;
    private final LocalDate dateCreation;

    public Utilisateur(String id, String nom, String prenom, String email) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.dateCreation = LocalDate.now();
    }
}
