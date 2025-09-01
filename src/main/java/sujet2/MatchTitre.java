package sujet2;

import lombok.Getter;

import java.time.LocalDate;

public class MatchTitre extends MatchOfficiel{
    @Getter
    private final String titre;

    public MatchTitre(int id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2, String titre) {
        super(id, date, endroit, combattant1, combattant2);
        this.titre = titre;
    }

    @Override
    public void terminer() {
        super.terminer();
        if (getPoints1() > getPoints2()) {
            getCombattant1().ajouterTitre(titre);
        } else if (getPoints2() > getPoints1()) {
            getCombattant2().ajouterTitre(titre);
        }
    }
}
