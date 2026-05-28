package com.taiwanmobile.auth.repository;

import com.taiwanmobile.auth.model.UserAccount;
import org.springframework.stereotype.Repository;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserRepository {

    private final Map<String, UserAccount> storage = new ConcurrentHashMap<>();

    public Optional<UserAccount> findByEmail(String email) {
        return Optional.ofNullable(storage.get(normalize(email)));
    }

    public void save(UserAccount userAccount) {
        storage.put(normalize(userAccount.getEmail()), userAccount);
    }

    private String normalize(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
