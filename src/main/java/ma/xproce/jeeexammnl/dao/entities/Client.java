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
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;
    private String nomClient;
    private String emailClient;
    private String addresClient;
    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY)
    private Collection<Commande> commandes;


}
