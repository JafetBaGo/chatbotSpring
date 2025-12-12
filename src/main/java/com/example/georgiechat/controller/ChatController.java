package com.example.georgiechat.controller;

import com.example.georgiechat.dto.ChatRequest;
import com.example.georgiechat.dto.ChatResponse;
import com.example.georgiechat.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping(value = "/respuesta", produces = MediaType.TEXT_PLAIN_VALUE)
    public String obtenerRespuesta(@RequestParam String pregunta) {
        return chatService.procesarMensaje(pregunta);
    }

    @PostMapping(value = "/message", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ChatResponse responder(@RequestBody ChatRequest request) {
        String respuesta = chatService.procesarMensaje(request.getPregunta());
        return new ChatResponse(respuesta);
    }
}
