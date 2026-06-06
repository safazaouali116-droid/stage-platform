package com.stage.platform.repository;

import com.stage.platform.entity.InternshipOffer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface InternshipOfferRepository extends JpaRepository<InternshipOffer, Long> {
    List<InternshipOffer> findByCompanyId(Long companyId);
    List<InternshipOffer> findByActiveTrue();
    List<InternshipOffer> findByDateLimiteAfter(LocalDateTime date);

    @Query("SELECT o FROM InternshipOffer o WHERE o.titre LIKE %:keyword% OR o.description LIKE %:keyword%")
    List<InternshipOffer> searchByKeyword(@Param("keyword") String keyword);
}