package com.app.eCommerce.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private int id;
        private String name;
        private String description;
        private String imageUrl;
        private Double price;

        @ManyToOne
        @JoinColumn(name ="column_id", nullable = false)
        private Category category;
}
