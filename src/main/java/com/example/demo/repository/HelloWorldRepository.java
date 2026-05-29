package com.example.demo.repository;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.Person;

public class HelloWorldRepository {

  List<Person> persons = new ArrayList<>();


  public HelloWorldRepository()
  {
    Person p1 = new Person("biraj","biraj bhusan sahoo",25);
    Person p2 = new Person("sambit","sambit pradhan",25);
    persons.add(p1);
    persons.add(p2);
  }
  public String getFullNameFromDatabase(final String name) {
    System.out.println("I am in repository.....");
    String fullName = "";
    for(Person p : persons){
      if(p.name.equalsIgnoreCase(name))
      {
        fullName = p.fullName;
      }
    }
    return fullName;
  }
}
