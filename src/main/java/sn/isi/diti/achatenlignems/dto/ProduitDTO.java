package sn.isi.diti.achatenlignems.dto;

import lombok.Data;

@Data
public class ProduitDTO {

    private String ref;
    private String name;
    private double stock;
    private Long userId;
}
