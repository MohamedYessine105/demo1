package tn.esprit.demo1.Entities;
import jakarta.persistence.*;
import lombok.*;
import tn.esprit.demo1.Enum.TypeChambre;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Chambre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long idChambre;
    private Long numeroChambre;

    @Enumerated(EnumType.STRING)
    private TypeChambre typeC;



    @ManyToOne
    Bloc blocs ;
    @OneToMany
    Set<Reservation> reservation;


}
