package com.wadzifa.encrypt.repository;

import org.springframework.data.repository.CrudRepository;

import com.wadzifa.encrypt.entity.UserDetail;

public interface DetailRepository extends CrudRepository<UserDetail, Long> {
    
}
