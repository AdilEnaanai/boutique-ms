package univ.fac.produitservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/info")
    public String info() {
        return "produit-service répond sur le port " + port;
    }
}

