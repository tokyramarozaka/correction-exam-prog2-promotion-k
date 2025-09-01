package sujet1;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class Groupe {
    private final String nom;
    private final Administrateur administrateur;
    private final List<Utilisateur> membres;
    private final List<Publication> publications;

    public List<Publication> getPublicationsParMotCle(String motCle) {
        return publications.stream()
                .filter(publication -> publication.getContent().toLowerCase().contains(motCle.toLowerCase()))
                .toList();
    }

    public boolean contientUtilisateur(Utilisateur utilisateur) {
        return membres.contains(utilisateur);
    }

    public long getNombreDePublications() {
        return publications.size();
    }
}
