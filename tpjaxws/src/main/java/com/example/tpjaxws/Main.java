package com.example.tpjaxws;

import jakarta.xml.ws.Endpoint;
import com.example.tpjaxws.presentation.ArticleSoapController;

public class Main {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:9999/ecommerce", new ArticleSoapController());
        System.out.println("Serveur démarré : http://localhost:9999/ecommerce");
    }
}
