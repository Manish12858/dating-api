package com.manish.datingapi.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="User name is mandatory")
    @Length(min=5,max=30,message = "User name should be minimum 5 chars to maximum 30 char.")
    private String userName;
    @NotBlank(message="Password is mandatory")
    @Length(min=5,max=30,message = "Password should be minimum 5 chars to maximum 30 chars.")
    private String password;
    @NotNull(message = "Age is mandatory")
    @Min(value=18, message = "Min age is 18")
    @Max(value=45, message = "Max age is 45")
    private int age;
    private String gender;
    @NotBlank(message = "Email is mandatory.")
    @Email(message="Please provide a valid email.")
    private String email;
    private String city;
    @NotBlank(message ="PhoneNumber is mandatory")
    @Length(message="Phone number should be of 10 digits.")
    private String phoneNumber;
    private String country;
    @OneToOne(mappedBy = "userAccount")
    private Interest interest;



}
