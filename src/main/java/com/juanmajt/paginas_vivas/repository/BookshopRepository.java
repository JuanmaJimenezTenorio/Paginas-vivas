package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Bookshop;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookshopRepository extends CrudRepository<Bookshop, Long> {

    Bookshop findByName(String name);
}
