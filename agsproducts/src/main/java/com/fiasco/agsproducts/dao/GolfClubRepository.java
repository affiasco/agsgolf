package com.fiasco.agsproducts.dao;

import com.fiasco.agsproducts.entity.GolfClub;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GolfClubRepository extends JpaRepository<GolfClub, Long> {
}
