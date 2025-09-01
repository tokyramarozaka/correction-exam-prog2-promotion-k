package sujet1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Sujet1Tests {
    private UtilisateurStandard rakoto;
    private Moderateur rabe;
    private Administrateur nirina;
    private Groupe groupe;
    private Publication publication;
    private Commentaire commentaire;

    @BeforeEach
    void setUp() {
        rakoto = new UtilisateurStandard("1", "Andry", "Rakoto", "test@mail.hei.school");
        rabe = new Moderateur("2", "Andria", "Rabe", "rabe@mail.hei.school");
        nirina = new Administrateur("3", "Nirina", "Rak", "rak@mail.hei.school");

        publication = new Publication("1", "Ceci est une publication");
        commentaire = new Commentaire("1", "Ceci est un commentaire");
        groupe = new Groupe("facedev", nirina,
                new ArrayList<>(List.of(rakoto, rabe, nirina)), new ArrayList<>());
    }

    @Test
    void creerPublication_ok() {
        rakoto.creerPublication(publication, groupe);
        assertEquals(1, groupe.getPublications().size());
    }

    @Test
    void commenterPublication_ok() {
        rakoto.commenterPublication(publication, commentaire);
        assertEquals(1, publication.getCommentaires().size());
    }

    @Test
    void supprimerPublication_ok() {
        rakoto.creerPublication(publication, groupe);
        rabe.supprimerPublication(groupe, publication);
        assertEquals(0, groupe.getPublications().size());
    }

    @Test
    void supprimerCommentaire_ok() {
        rakoto.commenterPublication(publication, commentaire);
        rabe.supprimerCommentaire(publication, commentaire);
        assertEquals(0, publication.getCommentaires().size());
    }

    @Test
    void supprimerUtilisateur_ok() {
        nirina.supprimerUtilisateur(groupe, rakoto);
        assertEquals(2, groupe.getMembres().size());
    }
}