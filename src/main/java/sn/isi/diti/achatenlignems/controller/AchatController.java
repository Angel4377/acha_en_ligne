package sn.isi.diti.achatenlignems.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.isi.diti.achatenlignems.dto.AchatDTO;
import sn.isi.diti.achatenlignems.service.IAchatService;

import java.util.List;

    @RestController
    @RequestMapping("/api/achats")
    @RequiredArgsConstructor
    public class AchatController {

        private final IAchatService achatService;

        @GetMapping
        public List<AchatDTO> getAchats(){
            return achatService.getAchats();
        }

        @GetMapping("/{id}")
        public AchatDTO getAchat(@PathVariable Long id){
            return achatService.getAchat(id);
        }

        @PostMapping
        public AchatDTO create(@RequestBody AchatDTO achatDTO){
            return achatService.createAchat(achatDTO);
        }

        @PutMapping("/{id}")
        public AchatDTO update(@PathVariable Long id,
                               @RequestBody AchatDTO achatDTO){
            return achatService.updateAchat(id, achatDTO);
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id){
            achatService.deleteAchat(id);
        }

}
