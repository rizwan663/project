package com.busbookingapp.service.impl;

import com.busbookingapp.entities.BusOperator;
import com.busbookingapp.repository.BusOperatorRepository;
import com.busbookingapp.service.BusOperatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BusOperatorServiceImpl implements BusOperatorService {

    @Autowired
    private BusOperatorRepository busOperatorRepository;


    @Override
    public BusOperator saveBusOperator(BusOperator busOperator) {

        return busOperatorRepository.save(busOperator);
    }


}
