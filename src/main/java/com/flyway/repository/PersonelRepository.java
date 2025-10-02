package com.flyway.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flyway.models.Personel;

@Repository
public interface PersonelRepository extends JpaRepository<Personel, Long> {

}
