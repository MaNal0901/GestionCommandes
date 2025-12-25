package ma.xproce.jeeexammnl.dao.repositories;

import ma.xproce.jeeexammnl.dao.entities.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByClientIdClient(Long idClient);
}
