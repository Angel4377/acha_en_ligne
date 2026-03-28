package sn.isi.diti.achatenlignems.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isi.diti.achatenlignems.entities.Ventes;

public interface IVenteRepository extends JpaRepository<Ventes, Long> {
}
