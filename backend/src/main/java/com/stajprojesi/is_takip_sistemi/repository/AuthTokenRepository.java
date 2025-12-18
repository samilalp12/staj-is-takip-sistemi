package com.stajprojesi.is_takip_sistemi.repository;

import com.stajprojesi.is_takip_sistemi.entity.AuthToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AuthTokenRepository extends JpaRepository<AuthToken, Long> {

	Optional<AuthToken> findByTokenSelector(String selector);
}
