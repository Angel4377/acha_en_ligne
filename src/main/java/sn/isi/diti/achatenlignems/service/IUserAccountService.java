package sn.isi.diti.achatenlignems.service;
import sn.isi.diti.achatenlignems.dto.UserAccountDTO;
import sn.isi.diti.achatenlignems.entities.UserAccount;

import java.util.List;
import java.util.Optional;

public interface IUserAccountService {

        List<UserAccountDTO> getUsers();

        UserAccountDTO getUser(Long id);

        UserAccountDTO createUser(UserAccountDTO user);

        UserAccountDTO updateUser(Long id, UserAccountDTO user);

        void deleteUser(Long id);

        Optional<UserAccount> findByEmail(String email);

        UserAccount save(UserAccount user);
}

