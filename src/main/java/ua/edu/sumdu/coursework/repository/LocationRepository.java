package ua.edu.sumdu.coursework.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ua.edu.sumdu.coursework.domain.Location;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface LocationRepository extends JpaRepository<Location, UUID> {

    List<Location> findByTravelPlanIdOrderByVisitOrderAsc(UUID travelPlanId);

    @Query("SELECT COALESCE(SUM(l.budget), 0) FROM Location l WHERE l.travelPlan.id = :planId")
    BigDecimal sumBudgetByPlanId(@Param("planId") UUID planId);

    @Query("SELECT COALESCE(MAX(l.visitOrder), 0) FROM Location l WHERE l.travelPlan.id = :planId")
    Integer maxVisitOrder(@Param("planId") UUID planId);
}