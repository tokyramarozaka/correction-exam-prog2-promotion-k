package sujet2;

import java.time.LocalDate;

public class MatchOfficiel extends MatchAmical{
    public MatchOfficiel(int id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2) {
        super(id, date, endroit, combattant1, combattant2);
    }

    @Override
    public void terminer() {
        super.terminer();
        if (getPoints1() > getPoints2()) {
            getCombattant1().victoire();
            getCombattant2().defaite();
        } else if (getPoints2() > getPoints1()) {
            getCombattant2().victoire();
            getCombattant1().defaite();
        } else {
            getCombattant1().egalite();
            getCombattant2().egalite();
        }
    }
}
