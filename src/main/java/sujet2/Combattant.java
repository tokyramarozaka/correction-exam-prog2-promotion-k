package sujet2;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Getter
@EqualsAndHashCode
@ToString
public class Combattant {
    private final String id;
    private final String nom;
    private final String prenom;
    private final String nomCombattant;
    private final double poids;
    private final List<String> titres = new ArrayList<>();
    private int victoires;
    private int defaites;
    private int egalites;

    public Combattant(String id, String nom, String prenom, String nomCombattant, double poids) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.nomCombattant = nomCombattant;
        this.poids = poids;
        this.victoires = 0;
        this.defaites = 0;
        this.egalites = 0;
    }

    public void victoire() {
        victoires++;
    }

    public void defaite() {
        defaites++;
    }

    public void egalite() {
        egalites++;
    }

    public void ajouterTitre(String titre) {
        titres.add(titre);
    }
}
