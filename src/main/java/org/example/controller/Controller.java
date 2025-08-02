package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping
@RestController
public class Controller {

//    http://localhost:8989/api/hello?message=hello
//    https://localhost:8778/api/hello?message=hello

    @PostMapping("/hello")
    public ResponseEntity<String> sendMessage(@RequestParam("message") String message) {
        log.debug("Received a request for greeting with name: {}", message);

        return ResponseEntity
                .ok()
                .body(message);
    }
}