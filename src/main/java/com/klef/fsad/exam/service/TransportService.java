package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportService {

    @Autowired
    private TransportRepository repository;

    public Transport addTransport(Transport transport) {
        if (transport.getTransportId() == null) {
            throw new RuntimeException("Transport ID must not be null");
        }
        return repository.save(transport);
    }

    public String deleteTransport(Long id) {
        repository.deleteById(id);
        return "Deleted";
    }
}