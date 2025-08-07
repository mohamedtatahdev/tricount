package com.hb.spring.tricount.repository;

import com.hb.spring.tricount.entity.ExpenseEntity;
import com.hb.spring.tricount.entity.GroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<ExpenseEntity, Long> {
    List<ExpenseEntity> findByGroup(GroupEntity group);

}
