package com.hb.spring.tricount.controller;

import com.hb.spring.tricount.dto.group.GroupCreateDTO;
import com.hb.spring.tricount.dto.group.GroupListingAllDTO;
import com.hb.spring.tricount.dto.group.GroupUpdateDTO;
import com.hb.spring.tricount.business.GroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/groups")
public class GroupController {
    private final GroupService groupService;

    @GetMapping("/all")
    public List<GroupListingAllDTO> findAll() {
        return groupService.getGroupListingAllDTO();
    }

    @PostMapping
    public ResponseEntity<GroupListingAllDTO> create(@Valid @RequestBody GroupCreateDTO dto) {
        GroupListingAllDTO createdGroup = groupService.createGroup(dto);

        return ResponseEntity
                .created(null)
                .body(createdGroup);
    }

    @PutMapping("edit/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Long id,
            @RequestBody GroupUpdateDTO dto
    ) {
        groupService.updateGroup(id, dto);
        return ResponseEntity.noContent().build(); // 204 No Content
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        groupService.deleteGroup(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

}