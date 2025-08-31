package com.busbookingapp.repository;


import com.busbookingapp.entities.UserOffer;
import com.busbookingapp.util.UserOfferId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserOfferRepository extends JpaRepository<UserOffer, UserOfferId> {
}