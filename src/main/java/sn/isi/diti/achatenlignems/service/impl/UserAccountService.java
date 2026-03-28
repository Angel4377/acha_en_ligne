package sn.isi.diti.achatenlignems.service.impl;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.isi.diti.achatenlignems.dao.IUserAccountRepository;
import sn.isi.diti.achatenlignems.dto.UserAccountDTO;
import sn.isi.diti.achatenlignems.entities.UserAccount;
import sn.isi.diti.achatenlignems.mapping.UserAccountMapper;
import sn.isi.diti.achatenlignems.service.IUserAccountService;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
@RequiredArgsConstructor

public class UserAccountService implements IUserAccountService {
    private final IUserAccountRepository iuserAccountRepository;
    private final UserAccountMapper userAccountMapper;

    @Override
    public List<UserAccountDTO> getUsers() {
        return iuserAccountRepository.findAll()
                .stream()
                .map(userAccountMapper::toUserAccountDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserAccountDTO getUser(Long id) {
        UserAccount user = iuserAccountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé"));

        return userAccountMapper.toUserAccountDTO(user);
    }

    @Override
    public UserAccountDTO createUser(UserAccountDTO userDTO) {

        UserAccount user = userAccountMapper.toUserAccount(userDTO);

        user = iuserAccountRepository.save(user);

        return userAccountMapper.toUserAccountDTO(user);
    }

    @Override
    public UserAccountDTO updateUser(Long id, UserAccountDTO userDTO) {

        UserAccount user = iuserAccountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé"));
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());

        user = iuserAccountRepository.save(user);

        return userAccountMapper.toUserAccountDTO(user);
    }

    @Override
    public void deleteUser(Long id) {

        UserAccount user = iuserAccountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé"));

        iuserAccountRepository.delete(user);
    }

    @Override
    public Optional<UserAccount> findByEmail(String email) {
        return Optional.empty();
    }
    @Override
    public UserAccount save(UserAccount user) {
        return iuserAccountRepository.save(user); // ✅ implémentation
    }

}
