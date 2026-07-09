package com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.controllers;

import com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.TestContainerCofiguration;
import com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.dto.EmployeeDto;
import com.demo.codingshuttle.springboot_deployement_with_ci.cd.week_8.entities.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

@AutoConfigureWebTestClient(timeout = "100000")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestContainerCofiguration.class)
public class AbstractIntegrationTest {

    @Autowired
     WebTestClient webTestClient;

    Employee testEmployee =Employee.builder()
//                .id(1L)

            .name("Karan")
                .email("karan@gmail.com")
                .salary(200L)
                .build();
    EmployeeDto testEmployeeDto=EmployeeDto.builder()
//                .id(1L)

            .name("Karan")
                .email("karan@gmail.com")
                .salary(200L)
                .build();
}
