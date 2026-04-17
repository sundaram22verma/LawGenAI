package com.company.LawGenAI.repository;

import com.company.LawGenAI.entities.LegalCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LegalCaseRepository extends JpaRepository<LegalCase, Long> {

    // Full-Text Search with LIKE fallback for reliability
    @Query("SELECT lc FROM LegalCase lc WHERE " +
            "LOWER(lc.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(lc.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<LegalCase> searchByKeyword(@Param("keyword") String keyword);

    // Search with Filters
    @Query("SELECT lc FROM LegalCase lc " +
            "WHERE (:courtName IS NULL OR LOWER(lc.courtName) = LOWER(:courtName)) " +
            "AND (:caseStatus IS NULL OR LOWER(lc.caseStatus) = LOWER(:caseStatus)) " +
            "AND (:filedDate IS NULL OR lc.filedDate = :filedDate)")
    List<LegalCase> filterCases(@Param("courtName") String courtName,
                                @Param("caseStatus") String caseStatus,
                                @Param("filedDate") LocalDate filedDate);



    List<LegalCase> findByJudge(String judgeName);
    List<LegalCase> findByJudgeIgnoreCase(String judgeName);

    @Query("SELECT DISTINCT lc.judge FROM LegalCase lc WHERE lc.judge IS NOT NULL")
    List<String> findAllJudgeNames();

}
