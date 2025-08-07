package com.hb.spring.tricount.business;

import com.hb.spring.tricount.dto.group.GroupCreateDTO;
import com.hb.spring.tricount.dto.group.GroupListingAllDTO;
import com.hb.spring.tricount.dto.group.GroupUpdateDTO;
import com.hb.spring.tricount.entity.GroupEntity;
import com.hb.spring.tricount.entity.UserEntity;
import com.hb.spring.tricount.mapper.GroupMapper;
import com.hb.spring.tricount.repository.GroupRepository;
import com.hb.spring.tricount.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;
    private final GroupMapper groupMapper;

    public List<GroupListingAllDTO> getGroupListingAllDTO() {

        // recupere l'email via le context car c'est ce que spring garde (email ou username)
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        //recupere l'utilisateur connecter via le mail
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        //recupere ses groupe
        List<GroupEntity> groups = groupRepository.findAllByMembers_Id(currentUser.getId());

        return groups.stream()
                .map(groupMapper::toDto)
                .toList();

    }

    public GroupListingAllDTO  createGroup(GroupCreateDTO dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        GroupEntity newGroup = groupMapper.groupCreateDTOToEntity(dto);
        newGroup.getMembers().add(currentUser);
        GroupEntity savedGroup = groupRepository.save(newGroup);

        return groupMapper.toDto(savedGroup);


    }

    public void updateGroup(Long id, GroupUpdateDTO dto) {
        // 1. Récupérer l'utilisateur connecté
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        // 2. Récupérer le groupe
        GroupEntity group = groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Groupe non trouvé"));

        // 3. Vérifier que l'utilisateur est membre du groupe
        if (!group.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Vous n'êtes pas le créateur de ce groupe");
        }

        // 4. Appliquer les modifications depuis le DTO
        groupMapper.updateGroupFromDTO(dto, group);

        // 5. Sauvegarder les changements
        groupRepository.save(group);
    }

    public void deleteGroup(Long id) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        GroupEntity group = groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Groupe non trouvé"));

        if (!group.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Vous n'êtes pas le créateur de ce groupe");
        }

        groupRepository.delete(group);
    }





}
