package tn.esprit.demo1.Entities;
import jakarta.persistence.*;
import lombok.*;

import java.util.Set;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Bloc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idBloc;
    private String nomBloc;
    private Long capaciteBloc;

    @ManyToOne()
    Foyer foyer;
    @OneToMany(mappedBy = "blocs")
    Set<Chambre> Chambre;

}
