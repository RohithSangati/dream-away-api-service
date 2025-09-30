package com.dreamaway.api.repository;

import com.dreamaway.api.entity.GetInTouch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GetInTouchRepository extends JpaRepository<GetInTouch, Long> {
}
