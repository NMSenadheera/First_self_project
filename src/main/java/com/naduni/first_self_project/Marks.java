package com.naduni.first_self_project;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class Marks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer marks;

    public Marks(){

    }
    public Marks(Integer id, Integer marks){
        this.id=id;
        this.marks=marks;
    }

    public int getId(){return id;}
    public int getMarks(){return marks;}

    public void setMarks(int marks){this.marks=marks;}
    public void setId(Integer id){this.id=id;}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Marks that = (Marks) o;
        return Objects.equals(id, that.id) && Objects.equals(marks, that.marks);
    }

    @Override
    public int hashCode() {return Objects.hash(id, marks);}
}
