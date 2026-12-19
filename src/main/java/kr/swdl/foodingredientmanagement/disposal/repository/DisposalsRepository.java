package kr.swdl.foodingredientmanagement.disposal.repository;

import kr.swdl.foodingredientmanagement.disposal.dto.HqDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.disposal.dto.StoreDisposalSerachFilterDTO;
import kr.swdl.foodingredientmanagement.disposal.vo.DisposalDetailVO;
import kr.swdl.foodingredientmanagement.disposal.vo.DisposalVO;
import kr.swdl.foodingredientmanagement.disposal.vo.HQDisposalListVO;
import kr.swdl.foodingredientmanagement.disposal.vo.StoreDisposalListVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DisposalsRepository {

    List<DisposalVO> getDisposals();

    DisposalVO getDisposalById(@Param("disposalId")Long disposalId);

    // select insert update delete
    int addDisposal(DisposalVO disposalsVO);

    int updateDisposal(DisposalVO disposalsVO);

    int approveDisposal(DisposalVO disposalsVO);

    public void deleteDisposalById(@Param("disposalId") Long disposalId);

    public List<HQDisposalListVO> getHqDisposals(HqDisposalSerachFilterDTO hqDisposalSerachFilterDTO);

    public List<StoreDisposalListVO> getStoreDisposals(StoreDisposalSerachFilterDTO storeDisposalSerachFilterDTO);

    public int getCountByTodayDisposed();

    public int getSumByTodayDisposedPrice();

    public int getCountNeedToConfirmByStoreId(Long storeId);

    public List<Long> getStoreIdsByHQId(Long userId);

    DisposalDetailVO getDisposalDetailByDisposalId(@Param("disposalId") Long disposalId);

    int updateDisposalStatusToCompleted(Long disposalId);

    int getCountNeedToUpdateAppInfoByStoreId(Long storeId);

    int getCountPendingDisposalsByStoreIds(@Param("storeIds") List<Long> storeIds);

    int getCountByTodayDisposedByStoreIds(@Param("storeIds") List<Long> storeIds);

    int getSumByTodayDisposedPriceByStoreIds(@Param("storeIds") List<Long> storeIds);
}
