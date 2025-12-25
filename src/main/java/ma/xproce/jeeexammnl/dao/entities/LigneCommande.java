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
public class LigneCommande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLigneCommande;


    @ManyToOne(fetch = FetchType.LAZY)

    private Produit produit;

    private int quantiteCommandee;



    @ManyToOne(fetch = FetchType.LAZY)
    private Commande commande;

}
