package sujet2;

import lombok.AllArgsConstructor;

import java.time.LocalDate;

public class MatchAmical extends Match {
    public MatchAmical(int id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2) {
        super(id, date, endroit, combattant1, combattant2);
    }

    @Override
    public void terminer() {
        this.termine = true;
    }
}
