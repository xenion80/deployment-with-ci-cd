package com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.services.impl;

import com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.services.DataService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class DataServiceImplProd implements DataService {
    @Override
    public String getData() {
        return "Prod Data";
    }
}
