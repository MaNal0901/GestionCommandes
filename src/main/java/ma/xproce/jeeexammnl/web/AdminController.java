package ma.xproce.jeeexammnl.web;

import ma.xproce.jeeexammnl.dao.entities.Commande;
import ma.xproce.jeeexammnl.dao.entities.Produit;
import ma.xproce.jeeexammnl.dao.repositories.CommandeRepository;
import ma.xproce.jeeexammnl.dao.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private CommandeRepository commandeRepository;


    @GetMapping("/dashboard")
    public String adminDashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/produits")
    public String afficherProduits(Model model) {
        List<Produit> produits = produitRepository.findAll();
        model.addAttribute("produits", produits);
        return "admin/produits";
    }
    @GetMapping("/ajouterProduit")
    public String afficherFormulaireAjout() {
        return "admin/ajouterProduit";
    }
    @PostMapping("/ajouterProduit")
    public String ajouterProduit(
            @RequestParam String nomProduit,
            @RequestParam String descProduit,
            @RequestParam float prixProduit,
            @RequestParam int quantiteProduit,
            RedirectAttributes redirectAttributes) {

        Produit p = new Produit();
        p.setNomProduit(nomProduit);
        p.setDescProduit(descProduit);
        p.setPrixProduit(prixProduit);
        p.setQuantiteProduit(quantiteProduit);

        produitRepository.save(p);

        redirectAttributes.addFlashAttribute("success", "Produit ajouté avec succès!");
        return "redirect:/admin/produits";
    }
    @GetMapping("/commandes")
    public String afficherCommandes(Model model) {
        List<Commande> commandes = commandeRepository.findAll();
        model.addAttribute("commandes", commandes);
        return "admin/commandes";
    }
}