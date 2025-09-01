package sujet1;

public class Moderateur extends UtilisateurStandard {
    public Moderateur(String id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
    }

    public void supprimerPublication(Groupe groupe, Publication publication) {
        groupe.getPublications().remove(publication);
    }

    public void supprimerCommentaire(Publication publication, Commentaire commentaire) {
        publication.getCommentaires().remove(commentaire);
    }
}
