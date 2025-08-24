package br.com.etecia.epictask.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private int quantity;
    private String location; // "Geladeira", "Despensa", etc.
    private LocalDate expirationDate;

    // Getters e Setters
    // (ou use @Data do Lombok se quiser facilitar)
}
