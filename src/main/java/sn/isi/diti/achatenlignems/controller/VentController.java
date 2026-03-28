package sn.isi.diti.achatenlignems.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.isi.diti.achatenlignems.dto.VenteDTO;
import sn.isi.diti.achatenlignems.service.IVenteService;

import java.util.List;

    @RestController
    @RequestMapping("/api/ventes")
    @RequiredArgsConstructor
    public class VentController {

        private final IVenteService venteService;

        @GetMapping
        public List<VenteDTO> getVentes(){
            return venteService.getVentes();
        }

        @GetMapping("/{id}")
        public VenteDTO getVente(@PathVariable Long id){
            return venteService.getVente(id);
        }

        @PostMapping
        public VenteDTO create(@RequestBody VenteDTO venteDTO){
            return venteService.createVente(venteDTO);
        }

        @PutMapping("/{id}")
        public VenteDTO update(@PathVariable Long id,
                               @RequestBody VenteDTO venteDTO){
            return venteService.updateVente(id, venteDTO);
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id){
            venteService.deleteVente(id);
        }

}
