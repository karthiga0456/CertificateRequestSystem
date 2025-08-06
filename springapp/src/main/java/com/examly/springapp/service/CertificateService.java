package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.CertificateRequest;
import com.examly.springapp.repository.CertificateRequestRepository;

@Service
public class CertificateService {
    
    @Autowired
    public CertificateRequestRepository repository;

    public CertificateRequest addRequest(CertificateRequest request){
        request.setStatus("Pending");
        return repository.save(request);
    }

    public List<CertificateRequest> getAllRequests(){
        return repository.findAll();
    }
}
