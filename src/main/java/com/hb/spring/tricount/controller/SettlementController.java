package com.hb.spring.tricount.controller;

import com.hb.spring.tricount.business.SettlementService;
import com.hb.spring.tricount.dto.SettlementResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/settlements")
@RequiredArgsConstructor
public class SettlementController {

    private final SettlementService settlementService;

    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<SettlementResponseDTO>> getSettlementsByGroup(@PathVariable Long groupId) {
        List<SettlementResponseDTO> settlements = settlementService.getSettlementsForGroup(groupId);
        return ResponseEntity.ok(settlements);
    }

}
