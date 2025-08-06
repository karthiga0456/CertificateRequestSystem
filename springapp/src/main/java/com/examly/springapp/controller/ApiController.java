package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.CertificateRequest;
import com.examly.springapp.service.CertificateService;

@RestController
@CrossOrigin
public class ApiController {
    
    @Autowired
    private CertificateService service;

    @PostMapping("/addRequest")
    public ResponseEntity<CertificateRequest> addRequest(@RequestBody CertificateRequest request){
        return ResponseEntity.ok(service.addRequest(request));
    }

    @GetMapping("/getAllRequests")
    public List<CertificateRequest> getAllRequest(){
        return service.getAllRequests();
    }
    
}
