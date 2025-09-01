package sujet1;

public class Administrateur extends Moderateur {
    public Administrateur(String id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
    }

    public void supprimerUtilisateur(Groupe groupe, Utilisateur utilisateur) {
        if (groupe.getAdministrateur().equals(this)) {
            groupe.getMembres().remove(utilisateur);
        }
    }
}
