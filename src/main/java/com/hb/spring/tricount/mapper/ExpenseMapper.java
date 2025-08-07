package com.hb.spring.tricount.mapper;

import com.hb.spring.tricount.dto.expense.ExpenseCreateDTO;
import com.hb.spring.tricount.dto.expense.ExpenseResponseDTO;
import com.hb.spring.tricount.entity.ExpenseEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ExpenseMapper {
    ExpenseEntity expenseCreateDTOToEntity(ExpenseCreateDTO dto);


    @Mapping(target = "paidBy", expression = "java(entity.getPaidBy().getFirstName() + \" \" + entity.getPaidBy().getLastName())")
    @Mapping(target = "groupId", source = "group.id")
    @Mapping(target = "category", expression = "java(entity.getExpenseCategory().toString())")
    ExpenseResponseDTO expenseResponseToDto(ExpenseEntity entity);

}
