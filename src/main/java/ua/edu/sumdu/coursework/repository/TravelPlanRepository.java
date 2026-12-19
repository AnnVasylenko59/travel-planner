package ua.edu.sumdu.coursework.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ua.edu.sumdu.coursework.domain.TravelPlan;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TravelPlanRepository extends JpaRepository<TravelPlan, UUID> {

    @EntityGraph(attributePaths = "locations")
    Optional<TravelPlan> findWithLocationsById(UUID id);

    @Query("""
            SELECT DISTINCT p FROM TravelPlan p
            LEFT JOIN FETCH p.locations
            WHERE (:currency IS NULL OR p.currency = :currency)
              AND (:fromDate IS NULL OR p.startDate >= :fromDate)
              AND (:toDate IS NULL OR p.endDate <= :toDate)
              AND (:publicOnly IS NULL OR p.isPublic = :publicOnly)
            ORDER BY p.updatedAt DESC
            """)
    List<TravelPlan> search(
            @Param("currency") String currency,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("publicOnly") Boolean publicOnly
    );
}