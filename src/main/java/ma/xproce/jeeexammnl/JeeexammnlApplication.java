package ma.xproce.jeeexammnl;

import ma.xproce.jeeexammnl.dao.entities.Client;
import ma.xproce.jeeexammnl.dao.entities.Commande;
import ma.xproce.jeeexammnl.dao.entities.LigneCommande;
import ma.xproce.jeeexammnl.dao.entities.Produit;
import ma.xproce.jeeexammnl.dao.entities.*;
import ma.xproce.jeeexammnl.dao.repositories.ClientRepository;
import ma.xproce.jeeexammnl.dao.repositories.CommandeRepository;
import ma.xproce.jeeexammnl.dao.repositories.LigneCommandeRepository;
import ma.xproce.jeeexammnl.dao.repositories.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class JeeexammnlApplication {

    public static void main(String[] args) {
        SpringApplication.run(JeeexammnlApplication.class, args);
    }
    @Bean
    CommandLineRunner testDaoLayer(
            ClientRepository clientRepository,
            ProduitRepository produitRepository,
            CommandeRepository commandeRepository,
            LigneCommandeRepository ligneCommandeRepository
    ) {

        return args -> {

            System.out.println("\n==========================================");
            System.out.println(" TEST DE LA COUCHE DAO - DÉBUT");
            System.out.println("==========================================\n");

            // =========================
            // TEST 1 : CLIENTS
            // =========================
            Client client1 = new Client(null, "Ahmed Benali",
                    "ahmed.benali@gmail.com",
                    "123 Rue Hassan II, Casablanca", null);

            Client client2 = new Client(null, "Fatima Zahra",
                    "fatima.zahra@hotmail.com",
                    "45 Avenue Mohammed V, Rabat", null);

            Client client3 = new Client(null, "Youssef Alami",
                    "youssef.alami@yahoo.fr",
                    "78 Boulevard Zerktouni, Marrakech", null);

            clientRepository.saveAll(List.of(client1, client2, client3));
            System.out.println("✅ Clients créés : " + clientRepository.count());

            // =========================
            // TEST 2 : PRODUITS
            // =========================
            Produit p1 = new Produit(null, "Laptop Dell XPS 15",
                    "Ordinateur portable haute performance", 12500, 15, null);

            Produit p2 = new Produit(null, "iPhone 15 Pro", "Smartphone dernière génération", 14999, 25, null);

            Produit p3 = new Produit(null, "Samsung Galaxy Tab S9",
                    "Tablette Android premium",
                    7500, 30, null);

            Produit p4 = new Produit(null, "AirPods Pro 2",
                    "Écouteurs sans fil",
                    2800, 50, null);

            Produit p5 = new Produit(null, "MacBook Air M3",
                    "Apple M3",
                    13500, 10, null);

            produitRepository.saveAll(List.of(p1, p2, p3, p4, p5));
            System.out.println("✅ Produits créés : " + produitRepository.count());

            // Commande 1
            Commande c1 = new Commande();
            c1.setStatusCommande(status.ENATTENTE);
            c1.setClient(client3);

            // Commande 2
            Commande c2 = new Commande();
            c2.setStatusCommande(status.CONFIRMEE);
            c2.setClient(client2);

            // Commande 3
            Commande c3 = new Commande();
            c3.setStatusCommande(status.EXPEDIEE);
            c3.setClient(client1);

            // Sauvegarde
            commandeRepository.saveAll(
                    List.of(c1, c2, c3)
            );


        };
    }

}
