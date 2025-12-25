package ma.xproce.jeeexammnl.dao.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Collection;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProduit;
    private String nomProduit;
    private String descProduit;
    private float prixProduit;
    private int quantiteProduit;
    @OneToMany(mappedBy = "produit", fetch = FetchType.LAZY)
    private Collection<LigneCommande> lignesCommande;

}
