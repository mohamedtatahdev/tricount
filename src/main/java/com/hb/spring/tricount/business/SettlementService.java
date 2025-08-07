package com.hb.spring.tricount.business;

import com.hb.spring.tricount.dto.SettlementResponseDTO;
import com.hb.spring.tricount.entity.GroupEntity;
import com.hb.spring.tricount.entity.SettlementEntity;
import com.hb.spring.tricount.entity.UserEntity;
import com.hb.spring.tricount.mapper.SettlementMapper;
import com.hb.spring.tricount.repository.GroupRepository;
import com.hb.spring.tricount.repository.SettlementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SettlementService {
    private final SettlementRepository settlementRepository;
    private final GroupRepository groupRepository;
    private final SettlementMapper settlementMapper;

    public List<SettlementResponseDTO> getSettlementsForGroup(Long groupId) {
        GroupEntity group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Groupe introuvable"));

        List<SettlementEntity> settlements = settlementRepository.findByGroup(group);
        return settlements.stream().map(settlementMapper::toDto).toList();
    }

    public void recalculateSettlements(Long groupId) {
        // 1. Récupérer le groupe
        GroupEntity group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Groupe introuvable"));

        // 2. Supprimer les anciens règlements
        settlementRepository.deleteByGroup(group);

        // 3. Calcul des soldes de chaque membre
        Map<UserEntity, Double> balances = new HashMap<>();
        group.getMembers().forEach(member -> balances.put(member, 0.0));

        // 4. Ajouter ou soustraire selon les dépenses
        group.getExpenses().forEach(expense -> {
            double part = expense.getAmount() / group.getMembers().size();
            for (UserEntity member : group.getMembers()) {
                if (member.equals(expense.getPaidBy())) {
                    // Le payeur a avancé pour tout le monde
                    balances.put(member, balances.get(member) + (expense.getAmount() - part));
                } else {
                    balances.put(member, balances.get(member) - part);
                }
            }
        });

        // 5. Séparer les débiteurs et créanciers
        List<Map.Entry<UserEntity, Double>> creditors = balances.entrySet().stream()
                .filter(entry -> entry.getValue() > 0)
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .toList();

        List<Map.Entry<UserEntity, Double>> debtors = balances.entrySet().stream()
                .filter(entry -> entry.getValue() < 0)
                .sorted((a, b) -> Double.compare(a.getValue(), b.getValue()))
                .toList();

        // 6. Créer les settlements (algorithme greedy)
        int i = 0, j = 0;
        while (i < creditors.size() && j < debtors.size()) {
            UserEntity creditor = creditors.get(i).getKey();
            double credit = creditors.get(i).getValue();

            UserEntity debtor = debtors.get(j).getKey();
            double debt = -debtors.get(j).getValue(); // négatif, on inverse

            double settledAmount = Math.min(credit, debt);

            SettlementEntity settlement = new SettlementEntity();
            settlement.setFrom(debtor);
            settlement.setTo(creditor);
            settlement.setAmount(settledAmount);
            settlement.setGroup(group);
            settlement.setPaid(false);

            settlementRepository.save(settlement);

            // Met à jour les montants restants
            creditors.get(i).setValue(credit - settledAmount);
            debtors.get(j).setValue(- (debt - settledAmount));

            if (credit - settledAmount <= 0.01) i++;
            if (debt - settledAmount <= 0.01) j++;
        }
    }
}
