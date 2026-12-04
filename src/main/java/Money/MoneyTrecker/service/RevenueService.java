package Money.MoneyTrecker.service;

import Money.MoneyTrecker.dto.RevenueRequest;
import Money.MoneyTrecker.dto.RevenueResponse;
import Money.MoneyTrecker.exception.RevenueNotFoundException;
import Money.MoneyTrecker.model.Revenue;
import Money.MoneyTrecker.repository.RevenueRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class RevenueService {
    private final RevenueRepository revenueRepository;

    public RevenueService(RevenueRepository revenueRepository){
        this.revenueRepository = revenueRepository;
    }

    public Page<RevenueResponse> getAll(Pageable pageable){
        return revenueRepository.findAll(pageable).map(this::fromRevenueToResponse);
    }

    public RevenueResponse fromRevenueToResponse(Revenue revenue){
        return new RevenueResponse(revenue.getId(), revenue.getAmount(), revenue.getComment());
    }

    public RevenueResponse getById(Long id){
        return revenueRepository.findById(id).map(this::fromRevenueToResponse).orElseThrow(() -> new RevenueNotFoundException(id));
    }

    public RevenueResponse create(RevenueRequest revenueRequest){
        Revenue revenue = new Revenue();
        revenue.setAmount(revenueRequest.amount());
        revenue.setComment(revenueRequest.comment());
        Revenue saved = revenueRepository.save(revenue);
        return fromRevenueToResponse(saved);
    }

    public void delete(Long id){
        revenueRepository.deleteById(id);
    }
}
