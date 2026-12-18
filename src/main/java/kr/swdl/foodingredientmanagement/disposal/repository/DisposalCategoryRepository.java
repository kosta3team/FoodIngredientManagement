package kr.swdl.foodingredientmanagement.disposal.repository;

import kr.swdl.foodingredientmanagement.repository.entitiy.DisposalCategories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DisposalCategoryRepository extends JpaRepository<DisposalCategories, Long> {
    List<DisposalCategories> findAllByDisposalType(String disposalType);
    @Query("SELECT DISTINCT disposalType  FROM DisposalCategories")
    List<String> getDisposalTypes();
    @Query("SELECT disposalReason  FROM DisposalCategories WHERE disposalType = :disposalType")
    List<String> getDisposalReasonsByDisposalType(@Param("disposalType") String disposalType);
}
