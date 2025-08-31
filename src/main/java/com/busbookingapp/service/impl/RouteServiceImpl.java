package com.busbookingapp.service.impl;

import com.busbookingapp.entities.Route;
import com.busbookingapp.repository.RouteRepository;
import com.busbookingapp.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RouteServiceImpl implements RouteService {
    @Autowired
    private RouteRepository routeRepository;

    @Override
    public Route saveRoute(Route route) {
        return routeRepository.save(route);
    }


}






