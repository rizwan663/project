package com.busbookingapp.controller;

import com.busbookingapp.entities.Bus;
import com.busbookingapp.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    @Autowired
    private BusService busService;

    @PostMapping
    public ResponseEntity<Bus> createBus(@RequestBody Bus bus) {
        Bus createdBus = busService.createBus(bus);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBus);
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<Bus> getBusById(@PathVariable("id") Long id) {
//        Bus bus = busService.getBusById(id);
//        return ResponseEntity.ok(bus);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Bus> updateBus(@PathVariable("id") Long id, @RequestBody Bus bus) {
//        Bus updatedBus = busService.updateBus(id, bus);
//        return ResponseEntity.ok(updatedBus);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteBusById(@PathVariable("id") Long id) {
//        busService.deleteBusById(id);
//        return ResponseEntity.noContent().build();
//    }
}
