package ma.xproce.jeeexammnl.service;
import ma.xproce.jeeexammnl.dao.entities.*;
import ma.xproce.jeeexammnl.dao.repositories.ClientRepository;
import ma.xproce.jeeexammnl.dao.repositories.CommandeRepository;
import ma.xproce.jeeexammnl.dao.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CommandeManager  implements ICommandeService {
    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
   private ProduitRepository produitRepository;

    @Autowired
    private ClientRepository clientRepository;
    @Override
    public void  updateProductStock(Long productId, int quantityChange) {

        Produit produit = produitRepository.findById(productId).get();

        if (produit == null) return;

        int nouvelleQuantite = produit.getQuantiteProduit() + quantityChange;

        if (nouvelleQuantite < 0) return;

        produit.setQuantiteProduit(nouvelleQuantite);
        produitRepository.save(produit);
    }

    @Override
    public Commande passerCommande(Long clientId, List<LigneCommande> lignesCommande) {

        Client client = clientRepository.findById(clientId).orElse(null);
        if (client == null) return null;

        Commande commande = new Commande();
        commande.setClient(client);
        commande.setStatusCommande(status.ENATTENTE);

        for (LigneCommande ligne : lignesCommande) {

            Produit produit = produitRepository
                    .findById(ligne.getProduit().getIdProduit())
                    .orElse(null);

            if (produit == null) continue;

            ligne.setCommande(commande);
            ligne.setProduit(produit);

            updateProductStock(produit.getIdProduit(),
                    -ligne.getQuantiteCommandee());
        }

        commande.setLigneCommandes(lignesCommande);

        return commandeRepository.save(commande);
    }
    @Override

    public List<Commande> getCommandesByClient(Long clientId) {

        if (!clientRepository.existsById(clientId)) {
            return List.of();
        }

        return commandeRepository.findByClientIdClient(clientId);
    }


}
