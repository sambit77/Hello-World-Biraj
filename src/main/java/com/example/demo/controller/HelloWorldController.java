package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.HellowWorldService;

@RestController
public class HelloWorldController {
  HellowWorldService hellowWorldService = new HellowWorldService();

  @GetMapping("/message")
  public String getMessage(@RequestParam String name) {

    System.out.println("I am in controller.....");

    return hellowWorldService.getMessage(name);
  }

}
