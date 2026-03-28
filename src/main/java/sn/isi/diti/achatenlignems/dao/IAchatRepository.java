package sn.isi.diti.achatenlignems.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isi.diti.achatenlignems.entities.Achats;

public interface IAchatRepository extends JpaRepository<Achats, Long> {

}
