package com.demo.productservices.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sample") //.... "/sample" is an ENDPOINT
public class SampleController {

    @GetMapping("/hello/{name}")
    public String sayHello(@PathVariable("name") String name)
    {
        return "Helloooww....."+name;
    }


    @GetMapping("/hi")
    public String sayHi()
    {
        return "HHiiii";
    }

}
