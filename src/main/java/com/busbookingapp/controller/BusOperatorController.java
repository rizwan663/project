package com.busbookingapp.controller;

import com.busbookingapp.entities.BusOperator;
import com.busbookingapp.service.BusOperatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/api")
public class BusOperatorController {

    @Autowired
    private BusOperatorService busOperatorService;
//localhost:8080/api/bus-operators
    @PostMapping("/bus-operators")
    public ResponseEntity<BusOperator> createBusOperator(@RequestBody  BusOperator busOperator) {
        BusOperator createdBusOperator = busOperatorService.saveBusOperator(busOperator);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBusOperator);
    }





}
