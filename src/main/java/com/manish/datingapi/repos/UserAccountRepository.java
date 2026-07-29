package com.manish.datingapi.repos;

import com.manish.datingapi.entities.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    List<UserAccount> findByAgeAndCityAndCountryAndIdNot(
            int age,
            String city,
            String country,
            Long id
    );
}
