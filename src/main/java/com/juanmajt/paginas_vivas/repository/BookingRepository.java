package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Booking;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends CrudRepository<Booking, Long> {
}
