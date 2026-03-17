package edu.tcu.cs.springboothelloworld.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class GreetingController {

    // localhost:8080/greeting?wizardName=harry
    @GetMapping("/greeting")
    public String greet(@RequestParam(name="wizardName", required = false, defaultValue = "World") String name) {

        return "Hello " + name + "!";
    }

}
