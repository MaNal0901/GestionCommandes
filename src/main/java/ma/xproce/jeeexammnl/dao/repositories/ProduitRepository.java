package ma.xproce.jeeexammnl.dao.repositories;

import ma.xproce.jeeexammnl.dao.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
