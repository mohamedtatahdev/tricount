package com.hb.spring.tricount.mapper;

import com.hb.spring.tricount.dto.SettlementResponseDTO;
import com.hb.spring.tricount.entity.SettlementEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SettlementMapper {
    @Mapping(target = "payer", expression = "java(entity.getFrom().getFirstName() + \" \" + entity.getFrom().getLastName())")
    @Mapping(target = "receiver", expression = "java(entity.getTo().getFirstName() + \" \" + entity.getTo().getLastName())")
    @Mapping(target = "groupId", source = "group.id")
    SettlementResponseDTO toDto(SettlementEntity entity);
}
