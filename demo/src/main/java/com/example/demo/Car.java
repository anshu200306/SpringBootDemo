package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Car {
    private  Engine engine;

//    public Car(Engine engine) {
//        this.engine = engine;
//    }

    @Autowired
    public void setEngine(Engine engine) {
        System.out.println("setEngine using setter Injection");
        this.engine = engine;
    }

    public void start() {
        engine.start();
        System.out.println("Car is moving>>>");
    }
}
