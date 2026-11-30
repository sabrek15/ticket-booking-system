package com.booking.core.repository;

import com.booking.core.domain.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByStatus(Event.EventStatus status);

    @Query(value = """
        SELECT e.* FROM events e
        WHERE e.status = 'PUBLISHED'
          AND (
              e.name ILIKE CONCAT('%', :query, '%')
              OR e.venue ILIKE CONCAT('%', :query, '%')
              OR similarity(e.name, :query) > 0.25
              OR similarity(e.venue, :query) > 0.25
          )
        ORDER BY greatest(similarity(e.name, :query), similarity(e.venue, :query)) DESC
    """, nativeQuery = true)
    List<Event> searchEventsFuzzy(@Param("query") String query);
}
