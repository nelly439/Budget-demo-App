package com.budget.budgetdemoapp.services;

import com.budget.budgetdemoapp.data.model.repository.Session;
import com.budget.budgetdemoapp.data.model.repository.SessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SessionService {
        private final SessionRepository sessionRepository;

        public Session createSession(String userId) {
            Session session = new Session();
            session.setUserId(userId);
            session.setSessionToken(UUID.randomUUID().toString());
            session.setCreatedAt(LocalDateTime.now());
            session.setExpiresAt(LocalDateTime.now().plusDays(7));
            return sessionRepository.save(session);
        }

        public Optional<Session> validateSession(String token) {
            return sessionRepository.findBySessionToken(token)
                    .filter(s -> s.getExpiresAt().isAfter(LocalDateTime.now()));
        }

        public void deleteSession(String token) {
            sessionRepository.deleteBySessionToken(token);
        }
    }

