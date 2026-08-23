package com.mysite.sbb.user.repository;

import com.mysite.sbb.user.entity.SiteUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<SiteUser, Long> {

    //UserSecurityService는 사용자 ID를 조회하는 기능이 필요하므로
    //사용자 ID로 SiteUser 엔티티를 조회하는 findByusername 메서드를 User 리포지터리에 추가
    Optional<SiteUser> findByUsername(String username);

}
