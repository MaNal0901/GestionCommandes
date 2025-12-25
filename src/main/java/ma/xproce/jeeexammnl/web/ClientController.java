package ma.xproce.jeeexammnl.web;
import ma.xproce.jeeexammnl.dao.entities.LigneCommande;
import ma.xproce.jeeexammnl.dao.repositories.CommandeRepository;
import org.springframework.ui.Model;
import ma.xproce.jeeexammnl.dao.entities.Commande;
import ma.xproce.jeeexammnl.dao.entities.Produit;
import ma.xproce.jeeexammnl.dao.repositories.ProduitRepository;
import ma.xproce.jeeexammnl.service.ICommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/client")
public class ClientController {
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private ICommandeService commandeService;


    @GetMapping("/dashboard")
    public String clientDashboard() {
        return "client/dashboard";
    }

    // Consulter tous les produits
    @GetMapping("/produits")
    public String produits(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "client/produits";
    }
    // GET - Afficher le formulaire
    @GetMapping("/commander")
    public String afficherFormulaireCommande(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "client/commander";
    }

    // POST - Traiter la commande
    @PostMapping("/commander")
    public String passerCommande(
            @RequestParam Long produitId,
            @RequestParam int quantite,
            RedirectAttributes redirectAttributes) {

        Long clientId = 1L;

        // Récupérer le produit
        Produit produit = produitRepository.findById(produitId).orElse(null);

        // Créer la ligne de commande
        LigneCommande ligneCommande = new LigneCommande();
        ligneCommande.setProduit(produit);
        ligneCommande.setQuantiteCommandee(quantite);

        // Appeler le service avec la liste
        commandeService.passerCommande(clientId, List.of(ligneCommande));

        redirectAttributes.addFlashAttribute("success", "Commande passée avec succès!");
        return "redirect:/client/commandes";
    }

    @GetMapping("/commandes")
    public String mesCommandes(Model model) {

        Long clientId = 1L;

        List<Commande> commandes = commandeRepository.findByClientIdClient(clientId);
        model.addAttribute("commandes", commandes);

        return "client/commandes";
    }
}
