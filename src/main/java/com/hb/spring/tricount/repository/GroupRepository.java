package com.hb.spring.tricount.repository;

import com.hb.spring.tricount.entity.GroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<GroupEntity, Long> {
    List<GroupEntity> findAllByMembers_Id(Long userId);


    Long id(Long id);
}
