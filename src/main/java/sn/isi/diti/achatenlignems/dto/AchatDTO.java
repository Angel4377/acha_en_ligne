package sn.isi.diti.achatenlignems.dto;

import lombok.Data;

import java.util.Date;

@Data
public class AchatDTO {

    private Long id;
    private Date dateP;
    private double quantity;
    private String productRef;
    private Long userId;
}
