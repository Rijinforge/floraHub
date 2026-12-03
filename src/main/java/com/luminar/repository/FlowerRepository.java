package com.luminar.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luminar.entity.Flower;

public interface FlowerRepository extends JpaRepository<Flower,Integer>{

}
