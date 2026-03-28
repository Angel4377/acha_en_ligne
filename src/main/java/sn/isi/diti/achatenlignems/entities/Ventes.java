package sn.isi.diti.achatenlignems.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Ventes {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private Date dateP;

        private double quantity;

        @ManyToOne
        private Produits product;

        @ManyToOne
        private UserAccount user;
    }

