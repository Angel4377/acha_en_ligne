package sn.isi.diti.achatenlignems.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isi.diti.achatenlignems.entities.Produits;
import sn.isi.diti.achatenlignems.entities.UserAccount;

import java.util.List;
import java.util.Optional;

public interface IUserAccountRepository extends JpaRepository<UserAccount, String> {


    Optional<UserAccount> findById(long Id);

}
