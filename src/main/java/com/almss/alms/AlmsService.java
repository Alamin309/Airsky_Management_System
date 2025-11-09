package com.almss.alms;
import com.almss.alms.Repository.realuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlmsService {
    @Autowired
    private realuRepository realuRepository;

    public boolean validateLogin(String email, String password) {
        return realuRepository.findByEmail(email)
                .map(realu -> realu.getPassword().equals(password))
                .orElse(false);
    }
}

