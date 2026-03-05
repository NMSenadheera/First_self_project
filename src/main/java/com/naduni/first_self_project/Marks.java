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
    private int id;
    private String mark;

    public Marks(){

    }
    public Marks(Integer id, String mark){
        this.id=id;
        this.mark=mark;
    }

    public int getId(){return id;}
    public String getMark(){return mark;}

    public void setMark(String mark){this.mark=mark;}
    public void setId(Integer id){this.id=id;}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Marks that = (Marks) o;
        return Objects.equals(id, that.id) && Objects.equals(mark, that.mark);
    }

    @Override
    public int hashCode() {return Objects.hash(id, mark);}
}
