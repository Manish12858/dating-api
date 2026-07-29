package com.manish.datingapi.controllers;


import com.manish.datingapi.entities.Interest;
import com.manish.datingapi.entities.UserAccount;
import com.manish.datingapi.repos.InterestRepository;
import com.manish.datingapi.repos.UserAccountRepository;
import jakarta.validation.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserAccountController {

    @Autowired
    private UserAccountRepository userRepo;
    @Autowired
    private InterestRepository interestRepo;

    @PostMapping("/users/register-user")
    public UserAccount registerUser(@RequestBody UserAccount userAccount){
        try{
            return userRepo.save(userAccount);
        }
        catch(ConstraintViolationException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,e.getMessage());
        }

    }

    @PostMapping("/interests/update")
    public Interest updateInterest(@RequestBody Interest interest){
        UserAccount userAccount=userRepo.findById(interest.getUserAccountId()).get();
        interest.setUserAccount(userAccount);
        return interestRepo.save(interest);
    }

    @GetMapping("/users/get/all")
   public List<UserAccount> getAllUsers(){
        return userRepo.findAll();
   }

   @DeleteMapping("/users/delete/{interestId}")
   public void deleteInterest(@PathVariable("interestId") Long interestId){
         interestRepo.deleteById(interestId);
   }

   @GetMapping("/users/matches/{userId}")
   public List<UserAccount> findMatches(@PathVariable("userId") Long id){
       UserAccount userAccount= userRepo.findById(id).orElse(null);
       return userRepo.findByAgeAndCityAndCountryAndIdNot(userAccount.getAge(), userAccount.getCity(), userAccount.getCountry(), userAccount.getId());
   }

}
