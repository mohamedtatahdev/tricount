package com.hb.spring.tricount;


import com.hb.spring.tricount.entity.*;
import com.hb.spring.tricount.repository.ExpenseRepository;
import com.hb.spring.tricount.repository.GroupRepository;
import com.hb.spring.tricount.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepo;
    private final GroupRepository groupRepo;
    private final ExpenseRepository expenseRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepo.count() > 3) return;

        // 🔐 Création des utilisateurs avec mot de passe encodé
        UserEntity alice = new UserEntity();
        alice.setFirstName("Alice");
        alice.setLastName("Dupont");
        alice.setEmail("alice@example.com");
        alice.setPassword(passwordEncoder.encode("password"));

        UserEntity bob = new UserEntity();
        bob.setFirstName("Bob");
        bob.setLastName("Martin");
        bob.setEmail("bob@example.com");
        bob.setPassword(passwordEncoder.encode("password"));

        UserEntity clara = new UserEntity();
        clara.setFirstName("Clara");
        clara.setLastName("Morel");
        clara.setEmail("clara@example.com");
        clara.setPassword(passwordEncoder.encode("password"));

        UserEntity daniel = new UserEntity();
        daniel.setFirstName("Daniel");
        daniel.setLastName("Roux");
        daniel.setEmail("daniel@example.com");
        daniel.setPassword(passwordEncoder.encode("password"));

        userRepo.saveAll(List.of(alice, bob, clara, daniel));

        // 👥 Création du groupe
        GroupEntity group = new GroupEntity();
        group.setName("Voyage à Barcelone");
        group.setMembers(Set.of(alice, bob, clara, daniel));
        groupRepo.save(group);

        // 💸 Création de dépenses
        ExpenseEntity e1 = new ExpenseEntity();
        e1.setLabel("Hôtel");
        e1.setAmount(300.0);
        e1.setExpenseCategory(ExpenseCategory.LOGEMENT);
        e1.setPaidBy(alice);
        e1.setGroup(group);
        e1.setCreatedAt(LocalDate.now());

        ExpenseEntity e2 = new ExpenseEntity();
        e2.setLabel("Dîner");
        e2.setAmount(100.0);
        e2.setExpenseCategory(ExpenseCategory.RESTAURANT_BAR);
        e2.setPaidBy(bob);
        e2.setGroup(group);
        e2.setCreatedAt(LocalDate.now());

        ExpenseEntity e3 = new ExpenseEntity();
        e3.setLabel("Musée");
        e3.setAmount(60.0);
        e3.setExpenseCategory(ExpenseCategory.COURSES);
        e3.setPaidBy(clara);
        e3.setGroup(group);
        e3.setCreatedAt(LocalDate.now());

        expenseRepo.saveAll(List.of(e1, e2, e3));

        System.out.println("✅ Données de test insérées !");
    }
}
