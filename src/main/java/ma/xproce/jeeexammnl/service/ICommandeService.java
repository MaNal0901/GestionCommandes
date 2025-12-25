package ma.xproce.jeeexammnl.service;

import ma.xproce.jeeexammnl.dao.entities.Commande;
import ma.xproce.jeeexammnl.dao.entities.LigneCommande;

import java.util.List;

public interface ICommandeService {
    List<Commande> getCommandesByClient(Long clientId);
    void updateProductStock(Long productId, int quantityChange);
    Commande passerCommande(Long clientId, List<LigneCommande> lignesCommande);
}
