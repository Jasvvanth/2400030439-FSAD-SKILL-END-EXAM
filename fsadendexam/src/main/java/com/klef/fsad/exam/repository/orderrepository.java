package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.order;

public interface orderrepository extends JpaRepository<order, Integer> 
{
}