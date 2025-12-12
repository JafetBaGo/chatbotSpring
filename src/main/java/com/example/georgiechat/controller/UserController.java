package com.example.georgiechat.controller;

import com.example.georgiechat.model.ClienteSolicitud;
import com.example.georgiechat.repository.ClienteSolicitudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private ClienteSolicitudRepository userRepository;


    @PostMapping
    public ClienteSolicitud save(@RequestBody ClienteSolicitud user) {
        return userRepository.save(user);
    }

    @GetMapping("/find")
    public List<ClienteSolicitud> findAll() {
        return userRepository.findAll();
    }
}
