package com.almss.alms.Repository;
import com.almss.alms.entities.realu;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface realuRepository extends JpaRepository<realu, Long> {
        Optional<realu> findByEmail(String email);
    }


