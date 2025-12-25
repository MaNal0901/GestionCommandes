package ma.xproce.jeeexammnl.dao.entities;
import jakarta.persistence.*;
import lombok.*;
import java.util.Collection;
import java.util.Date;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCommand;
    @Enumerated(EnumType.STRING)
    private status statusCommande;
    @ManyToOne(fetch = FetchType.LAZY)
    private Client client;
    @OneToMany(mappedBy = "commande",fetch = FetchType.LAZY)
    private Collection<LigneCommande> ligneCommandes;

}
