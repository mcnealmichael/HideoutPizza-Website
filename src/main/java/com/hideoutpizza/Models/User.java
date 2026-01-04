package com.hideoutpizza.Models;

import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Transactional
@Getter @Setter
@NoArgsConstructor
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@Data
public class User {
    @Id
    @GeneratedValue
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String streetAddress;
    private String city;
    private String state;
    private String zipcode;
    private String phoneNumber;
    private String email;

    public User(String username,
                String firstName, 
                String lastName, 
                String streetAddress, 
                String city, String state, 
                String zipcode, 
                String phoneNumber, 
                String email) {
                    this.username = username;
                    this.firstName = firstName;
                    this.lastName = lastName;
                    this.streetAddress = streetAddress;
                    this.city = city;
                    this.state = state;
                    this.zipcode = zipcode;
                    this.phoneNumber = phoneNumber;
                    this.email = email;
                }
}
