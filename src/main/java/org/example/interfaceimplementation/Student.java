package org.example.interfaceimplementation;

import java.util.Objects;
import java.math.BigDecimal;

public final class Student {
    private final String name;
    private final String rollNumber;
    private final BigDecimal marks;

    private Student(Builder builder){
        this.name = builder.name;
        this.rollNumber = builder.rollNumber;
        this.marks = builder.marks;
    }

    public static Builder builder(){
        return new Builder();
    }

    public String getName(){ return name; }
    public String getRollNumber() { return rollNumber;}
    public BigDecimal getMarks() { return marks;};

    public static final class Builder {

        private static final BigDecimal maxMarks = new BigDecimal("100");
        private  String name;
        private  String rollNumber;
        private  BigDecimal marks;

        private Builder(){}

        public Builder name(String name){
            this.name = name;
            return this;
        }

        public Builder rollNumber(String rollNumber){
            this.rollNumber = rollNumber;
            return this;
        }

        public Builder marks(BigDecimal marks){
            this.marks = marks;
            return this;
        }

        public Student build() {
            Objects.requireNonNull(name,"Name");
            Objects.requireNonNull(rollNumber, "Roll");
            Objects.requireNonNull(marks, "Marks");
            if(name.isBlank()){
                throw new IllegalArgumentException("Name must not be null");
            }
            if(rollNumber.isBlank()){
                throw new IllegalArgumentException("Roll Number must not be null");
            }
            if((marks.compareTo(BigDecimal.ZERO) <0) || (marks.compareTo(maxMarks) >0)){
                throw new IllegalArgumentException("Marks must be between 0 and 100");
            }
            return new Student(this);
        }

    }
}

