package net.javaguides.empdb.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
//to generate getter methods for these instant variables
@Setter
//to generate setter methods for these instant variables
@AllArgsConstructor
//Generates a constructor with one parameter for every field
@NoArgsConstructor
//Generates a constructor with no parameters.
@Entity
//to specify a class as JPA entity
//@Table Specifies the table name as employee
@Table(name = "employees")

public class Employee {

    //primary key
    @Id
    //generate primary key, used to increment the id number
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@Column specifies the headings
    @Column(name = "first name")
    private String firstName;

    @Column(name = "last name")
    private String lastName;

    @Column(name = "email id", nullable = false, unique = true)
    private String email;

}
