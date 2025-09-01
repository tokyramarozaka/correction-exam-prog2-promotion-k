package sujet2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Sujet2Tests {

    private Ligue ligue;
    private Combattant c1;
    private Combattant c2;

    @BeforeEach
    public void setUp() {
        c1 = new Combattant("1", "Doe", "John", "The Fighter", 80.0);
        c2 = new Combattant("2", "Smith", "Jane", "The Warrior", 75.0);
        ligue = new Ligue("UFC Test", new ArrayList<>(List.of(c1, c2)), new HashSet<>());
    }

    @Test
    public void testMatchAmical() {
        var match = new MatchAmical(1, LocalDate.now(), "Paris", c1, c2);
        match.setPoints1(10);
        match.setPoints2(5);
        match.terminer();
        assertEquals(0, c1.getVictoires());
        assertEquals(0, c1.getDefaites());
        assertEquals(0, c2.getVictoires());
        assertEquals(0, c2.getDefaites());
        assertTrue(match.isTermine());
    }

    @Test
    public void testMatchOfficielVictoire() {
        var match = new MatchOfficiel(2, LocalDate.now(), "Londres", c1, c2);
        ligue.ajouterMatch(match);
        match.setPoints1(15);
        match.setPoints2(10);
        match.terminer();
        assertEquals(1, c1.getVictoires());
        assertEquals(0, c1.getDefaites());
        assertEquals(0, c2.getVictoires());
        assertEquals(1, c2.getDefaites());
        assertTrue(match.isTermine());
    }

    @Test
    public void testMatchOfficielEgalite() {
        var match = new MatchOfficiel(3, LocalDate.now(), "Abu Dhabi", c1, c2);
        match.setPoints1(10);
        match.setPoints2(10);
        match.terminer();
        assertEquals(0, c1.getVictoires());
        assertEquals(0, c1.getDefaites());
        assertEquals(1, c1.getEgalites());
        assertEquals(0, c2.getVictoires());
        assertEquals(0, c2.getDefaites());
        assertEquals(1, c2.getEgalites());
    }

    @Test
    public void testMatchTitreVictoire() {
        var match = new MatchTitre(4, LocalDate.now(), "Londres", c1, c2, "Champion Poids Moyen");
        match.setPoints1(20);
        match.setPoints2(15);
        match.terminer();
        assertEquals(1, c1.getVictoires());
        assertEquals(0, c1.getDefaites());
        assertEquals(0, c2.getVictoires());
        assertEquals(1, c2.getDefaites());
        assertTrue(c1.getTitres().contains("Champion Poids Moyen"));
        assertFalse(c2.getTitres().contains("Champion Poids Moyen"));
    }
}
