package com.hb.spring.tricount.mapper;

import com.hb.spring.tricount.dto.group.GroupCreateDTO;
import com.hb.spring.tricount.dto.group.GroupListingAllDTO;
import com.hb.spring.tricount.dto.group.GroupUpdateDTO;
import com.hb.spring.tricount.entity.GroupEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

// creation entite vers dto
//affichage dto vers entite
@Mapper(componentModel = "spring")
public interface GroupMapper {
    GroupListingAllDTO toDto(GroupEntity entity);

    GroupEntity groupCreateDTOToEntity(GroupCreateDTO dto);

    GroupUpdateDTO groupUpdateToDTO(GroupEntity entity);

    @Mapping(target = "id", ignore = true) // on ignore l'id s'il est présent
    @Mapping(target = "members", ignore = true) // on ne modifie pas les membres ici
    @Mapping(target = "expenses", ignore = true) // idem
    @Mapping(target = "settlements", ignore = true) // idem
    void updateGroupFromDTO(GroupUpdateDTO dto, @MappingTarget GroupEntity entity);

}
