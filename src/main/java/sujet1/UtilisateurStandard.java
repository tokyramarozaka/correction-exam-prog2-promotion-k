package sujet1;

public class UtilisateurStandard extends Utilisateur{
    public UtilisateurStandard(String id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
    }

    public void creerPublication(Publication publication, Groupe groupe) {
        if (publication == null) {
            throw new IllegalArgumentException("Publication ne peut pas être nulle");
        }
        groupe.getPublications().add(publication);
    }

    public void commenterPublication(Publication publication, Commentaire commentaire) {
        publication.getCommentaires().add(commentaire);
    }
}
