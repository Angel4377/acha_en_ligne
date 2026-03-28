package sn.isi.diti.achatenlignems.mapping;
import org.mapstruct.Mapper;
import sn.isi.diti.achatenlignems.dto.ProduitDTO;
import sn.isi.diti.achatenlignems.dto.UserAccountDTO;
import sn.isi.diti.achatenlignems.entities.Produits;
import sn.isi.diti.achatenlignems.entities.UserAccount;


@Mapper(componentModel = "spring")

public interface UserAccountMapper {

    UserAccountDTO toUserAccountDTO(UserAccount userAccount);

    UserAccount toUserAccount(UserAccountDTO UserAccountDTO);


}
