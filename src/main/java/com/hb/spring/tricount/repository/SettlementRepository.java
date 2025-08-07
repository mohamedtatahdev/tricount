package com.hb.spring.tricount.repository;

import com.hb.spring.tricount.entity.GroupEntity;
import com.hb.spring.tricount.entity.SettlementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SettlementRepository extends JpaRepository<SettlementEntity, Long> {
    List<SettlementEntity> findByGroup(GroupEntity group);

    void deleteByGroup(GroupEntity group);


}
