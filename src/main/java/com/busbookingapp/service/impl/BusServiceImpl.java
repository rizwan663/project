package com.busbookingapp.service.impl;

import com.busbookingapp.entities.Bus;
import com.busbookingapp.entities.Schedule;

import com.busbookingapp.repository.BusRepository;
import com.busbookingapp.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class BusServiceImpl implements BusService {

    @Autowired
    private BusRepository busRepository;

    @Override
    public Bus createBus(Bus bus) {
        return busRepository.save(bus);
    }

}
