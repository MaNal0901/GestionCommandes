package ma.xproce.jeeexammnl.dao.repositories;

import ma.xproce.jeeexammnl.dao.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
