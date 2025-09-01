package sujet2;

import lombok.Setter;

import java.time.LocalDate;

public abstract class Match {
    private final Combattant combattant1;
    private final Combattant combattant2;
    private final int id;
    private final LocalDate date;
    private final String endroit;
    @Setter //puisqu'on va devoir le modifier au cours du match
    private int points1;
    @Setter
    private int points2;
    protected boolean termine;

    public Match(int id, LocalDate date, String endroit, Combattant combattant1, Combattant combattant2) {
        this.id = id;
        this.date = date;
        this.endroit = endroit;
        this.combattant1 = combattant1;
        this.combattant2 = combattant2;
        this.points1 = 0;
        this.points2 = 0;
        this.termine = false;
    }

    public abstract void terminer();

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getEndroit() {
        return endroit;
    }

    public Combattant getCombattant1() {
        return combattant1;
    }

    public Combattant getCombattant2() {
        return combattant2;
    }

    public boolean isTermine() {
        return termine;
    }

    public int getPoints1() {
        return points1;

    }
    public int getPoints2() {
        return points2;
    }
}
