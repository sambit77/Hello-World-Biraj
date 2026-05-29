package com.example.demo.service;

import com.example.demo.repository.HelloWorldRepository;

public class HellowWorldService {
  HelloWorldRepository helloWorldRepository = new HelloWorldRepository();
  public String getMessage(final String name) {
    System.out.println("I am in service.....");

    String fullName = helloWorldRepository.getFullNameFromDatabase(name);
    fullName = fullName.toUpperCase();
    System.out.println("Full nam,e fetched from database "+fullName);

    return "Hello "+fullName;
  }
}
