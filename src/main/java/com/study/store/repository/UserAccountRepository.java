package com.study.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.study.store.entity.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

}
