package com.hb.spring.tricount.business;

import com.hb.spring.tricount.dto.expense.ExpenseCreateDTO;
import com.hb.spring.tricount.dto.expense.ExpenseListingAll;
import com.hb.spring.tricount.dto.expense.ExpenseResponseDTO;
import com.hb.spring.tricount.entity.ExpenseCategory;
import com.hb.spring.tricount.entity.ExpenseEntity;
import com.hb.spring.tricount.entity.GroupEntity;
import com.hb.spring.tricount.entity.UserEntity;
import com.hb.spring.tricount.mapper.ExpenseMapper;
import com.hb.spring.tricount.repository.ExpenseRepository;
import com.hb.spring.tricount.repository.GroupRepository;
import com.hb.spring.tricount.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final ExpenseMapper expenseMapper;
    private final ExpenseRepository expenseRepository;
    private final SettlementService settlementService;

    public ExpenseResponseDTO createExpense(ExpenseCreateDTO expenseCreateDTO, Long groupId) {
        //recupere le user
     String email = SecurityContextHolder.getContext().getAuthentication().getName();
     UserEntity currentUser = userRepository.findByEmail(email);
     if (currentUser == null) {
         throw new RuntimeException("Utilisateur non trouvé");
     }

     GroupEntity group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Groupe non trouvé"));

        if (!group.getMembers().contains(currentUser)) {
            throw new RuntimeException("Vous n'êtes pas membre de ce groupe");
        }

        UserEntity payer = userRepository.findById(expenseCreateDTO.paidById())
                .orElseThrow(() -> new RuntimeException("Payeur non trouvé"));

        if (!group.getMembers().contains(payer)) {
            throw new RuntimeException("Vous devez être membre du groupe pour ajouter une dépense");
        }


        ExpenseEntity expense = expenseMapper.expenseCreateDTOToEntity(expenseCreateDTO);

        expense.setGroup(group);
        expense.setPaidBy(payer);

        ExpenseEntity savedExpense = expenseRepository.save(expense);
        settlementService.recalculateSettlements(group.getId());

        return expenseMapper.expenseResponseToDto(savedExpense);

    }

    public List<ExpenseListingAll> getAllExpensesByGroup(Long groupId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        GroupEntity group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Groupe non trouvé"));

        if (!group.getMembers().contains(currentUser)) {
            throw new RuntimeException("Vous n'êtes pas membre de ce groupe");
        }

        List<ExpenseEntity> expenses = expenseRepository.findByGroup(group);

        return expenses.stream()
                .map(expense -> new ExpenseListingAll(
                        expense.getExpenseCategory(),
                        expense.getLabel(),
                        expense.getPaidBy().getFirstName() + " " + expense.getPaidBy().getLastName(),
                        expense.getAmount()
                ))
                .toList();
    }

    public ExpenseResponseDTO getExpenseById(Long expenseId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        ExpenseEntity expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Dépense non trouvée"));

        if (!expense.getGroup().getMembers().contains(currentUser)) {
            throw new RuntimeException("Vous n'avez pas accès à cette dépense");
        }

        return expenseMapper.expenseResponseToDto(expense);
    }

    public ExpenseResponseDTO updateExpense(Long expenseId, ExpenseCreateDTO dto) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        ExpenseEntity expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Dépense non trouvée"));

        if (!expense.getPaidBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Vous n'êtes pas l'auteur de cette dépense");
        }

        if (!expense.getGroup().getMembers().contains(currentUser)) {
            throw new RuntimeException("Vous n'avez pas accès à cette dépense");
        }

        // 4. Récupérer le payeur (s'il a changé)
        UserEntity payer = userRepository.findById(dto.paidById())
                .orElseThrow(() -> new RuntimeException("Payeur non trouvé"));

        if (!expense.getGroup().getMembers().contains(payer)) {
            throw new RuntimeException("Le payeur doit faire partie du groupe");
        }

        expense.setLabel(dto.label());
        expense.setAmount(dto.amount());
        expense.setPaidBy(payer);
        expense.setExpenseCategory(ExpenseCategory.valueOf(dto.category().name()));

        ExpenseEntity updated = expenseRepository.save(expense);
        settlementService.recalculateSettlements(expense.getGroup().getId());

        return expenseMapper.expenseResponseToDto(expense);
    }



    public void deleteExpense(Long expenseId) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        UserEntity currentUser = userRepository.findByEmail(email);
        if (currentUser == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        ExpenseEntity expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Dépense non trouvée"));

        if (!expense.getPaidBy().getId().equals(currentUser.getId())) {
            throw new RuntimeException("Vous ne pouvez supprimer que vos propres dépenses");
        }

        Long groupId = expense.getGroup().getId();
        expenseRepository.delete(expense);
        settlementService.recalculateSettlements(groupId); // 👈 recalcul auto

    }



}
