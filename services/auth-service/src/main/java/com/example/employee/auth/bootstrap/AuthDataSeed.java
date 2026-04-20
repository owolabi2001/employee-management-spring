package com.example.employee.auth.bootstrap;

import com.example.employee.auth.domain.Role;
import com.example.employee.auth.domain.RoleRepository;
import com.example.employee.auth.domain.UserAccount;
import com.example.employee.auth.domain.UserAccountRepository;
import com.example.employee.auth.security.RoleNames;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Profile("!test")
public class AuthDataSeed implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AuthDataSeed.class);

    private final RoleRepository roles;
    private final UserAccountRepository users;
    private final Argon2PasswordEncoder passwordEncoder;

    public AuthDataSeed(RoleRepository roles, UserAccountRepository users, Argon2PasswordEncoder passwordEncoder) {
        this.roles = roles;
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        seedRole(RoleNames.ADMIN);
        seedRole(RoleNames.HR);
        seedRole(RoleNames.EMPLOYEE);

        if (users.findByEmailIgnoreCase("hr@local.dev").isEmpty()) {
            UserAccount hr = new UserAccount();
            hr.setEmail("hr@local.dev");
            hr.setPasswordHash(passwordEncoder.encode("ChangeMe!123"));
            hr.setFullName("HR Demo");
            hr.addRole(roles.findByName(RoleNames.HR).orElseThrow());
            hr.addRole(roles.findByName(RoleNames.EMPLOYEE).orElseThrow());
            users.save(hr);
            log.info("Seeded HR user hr@local.dev / ChangeMe!123");
        }

        if (users.findByEmailIgnoreCase("admin@local.dev").isEmpty()) {
            UserAccount admin = new UserAccount();
            admin.setEmail("admin@local.dev");
            admin.setPasswordHash(passwordEncoder.encode("ChangeMe!123"));
            admin.setFullName("Admin Demo");
            admin.addRole(roles.findByName(RoleNames.ADMIN).orElseThrow());
            users.save(admin);
            log.info("Seeded ADMIN user admin@local.dev / ChangeMe!123");
        }
    }

    private void seedRole(String name) {
        if (roles.findByName(name).isEmpty()) {
            Role r = new Role();
            r.setName(name);
            roles.save(r);
        }
    }
}
