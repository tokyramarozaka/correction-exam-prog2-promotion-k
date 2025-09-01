package sujet1;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Getter
@ToString
@EqualsAndHashCode
public class Publication {
    private final String id;
    private final LocalDate creationDate;
    private final String content;
    private final List<Commentaire> commentaires;

    public Publication(String id, String content) {
        this(id, LocalDate.now(), content, new ArrayList<>());
    }
}
