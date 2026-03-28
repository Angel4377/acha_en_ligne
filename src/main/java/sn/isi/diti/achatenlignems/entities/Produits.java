package sn.isi.diti.achatenlignems.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produits {

    @Id
    private String ref;

    private String name;

    private double stock;

    @ManyToOne
    private UserAccount user;

}
