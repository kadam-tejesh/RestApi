package com.example.rest;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElement;

@Entity(name="StudentDetails")
@XmlRootElement
public class Alien  {

    private String name;
    @Id
    private int marks;

    // ✅ must be public for JAXB
    public Alien() {
    }

    @XmlElement
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    @XmlElement
    public int getMarks(){
        return marks;
    }

    public void setMarks(int marks){
        this.marks = marks;
    }

    @Override
    public String toString(){
        return name + " " + marks;
    }
}

