package com.example.studentservice;

import com.example.studentservice.soap.StudentSoapService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.xml.ws.Endpoint;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);

        Endpoint.publish("http://localhost:8081/soap/student", new StudentSoapService());
    }
}