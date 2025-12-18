package com.stajprojesi.is_takip_sistemi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stajprojesi.is_takip_sistemi.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
