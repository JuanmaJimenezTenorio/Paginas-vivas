package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {

    User findByEmail(String email);
}
