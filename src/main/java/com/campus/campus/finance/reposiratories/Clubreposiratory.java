package com.campus.campus.finance.reposiratories;

import com.campus.campus.finance.entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Clubreposiratory extends JpaRepository<Club, Long> {
}

