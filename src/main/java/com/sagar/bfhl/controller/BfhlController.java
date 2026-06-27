package com.sagar.bfhl.controller;

import com.sagar.bfhl.dto.RequestDTO;
import com.sagar.bfhl.dto.ResponseDTO;
import com.sagar.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;

    @PostMapping
    public ResponseEntity<ResponseDTO> process(@RequestBody RequestDTO request) {
        return ResponseEntity.ok(bfhlService.process(request));
    }
}