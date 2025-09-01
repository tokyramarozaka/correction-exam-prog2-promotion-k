package sujet2;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Set;

@AllArgsConstructor
@Getter
public class Ligue {
    private final String nom;
    private final List<Combattant> combattants;
    private final Set<Match> matchs;

    public void ajouterMatch(Match match) {
        matchs.add(match);
    }

    public List<Match> getMatchsParCombattant(Combattant combattant) {
        return matchs.stream()
                .filter(match -> match.getCombattant1().equals(combattant) || match.getCombattant2().equals(combattant))
                .toList();
    }
}
