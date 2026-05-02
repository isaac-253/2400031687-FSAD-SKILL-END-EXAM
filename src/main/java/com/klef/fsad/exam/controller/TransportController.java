package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transport")
public class TransportController {

    @Autowired
    private TransportService service;

    @PostMapping
    public Transport addTransport(@RequestBody Transport transport) {
        return service.addTransport(transport);
    }

    @DeleteMapping("/{id}")
    public String deleteTransport(@PathVariable Long id) {
        return service.deleteTransport(id);
    }
}