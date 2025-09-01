package sujet1;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@ToString
@EqualsAndHashCode
public class Commentaire {
    private final String id;
    private final String content;
    private final LocalDate creationDate;

    public Commentaire(String id, String content) {
        this.id = id;
        this.content = content;
        this.creationDate = LocalDate.now();
    }
}
