package com.klu.model;

import org.springframework.stereotype.Component;

@Component
public class Certification {

private int id = 101;
private String name = "Java Certification";
private String dateOfCompletion = "2026";

public String toString() {
return "Certification ID: " + id +
"\nCertification Name: " + name +
"\nDate Of Completion: " + dateOfCompletion;
}

}