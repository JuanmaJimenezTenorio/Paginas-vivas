package com.juanmajt.paginas_vivas.repository;

import com.juanmajt.paginas_vivas.domain.Publisher;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublisherRepository extends CrudRepository<Publisher, Long> {

    Publisher findByName(String name);

    @Query(value = """
        SELECT publisher
        FROM Publisher publisher
        WHERE (:ebookRatio IS NULL OR publisher.ebookRatio >= :ebookRatio)
            AND (:active IS NULL OR publisher.active = :active)
            AND (:postalCode IS NULL OR publisher.postalCode = :postalCode)
        """)
    List<Publisher> findWithFilters
            (@Param("ebookRatio") Float ebookRatio,
             @Param("active") Boolean active,
             @Param("postalCode") Integer postalCode);
}
