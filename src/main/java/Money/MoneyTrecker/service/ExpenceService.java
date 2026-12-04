package Money.MoneyTrecker.service;

import Money.MoneyTrecker.dto.ExpenceRequest;
import Money.MoneyTrecker.dto.ExpenceResponse;
import Money.MoneyTrecker.exception.ExpenceNotFoundException;
import Money.MoneyTrecker.model.Expence;
import Money.MoneyTrecker.repository.ExpenceRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ExpenceService {
    private final ExpenceRepository expenceRepository;

    public ExpenceService(ExpenceRepository expenceRepository){
        this.expenceRepository = expenceRepository;
    }

    public Page<ExpenceResponse> getAll(Pageable pageable){
        return expenceRepository.findAll(pageable).map(this::fromExpenceToResponse);
    }

    public ExpenceResponse fromExpenceToResponse(Expence expence){
        return new ExpenceResponse(expence.getId(), expence.getAmount(), expence.getComment());
    }

    public ExpenceResponse getById(Long id){
        return expenceRepository.findById(id).map(this::fromExpenceToResponse).orElseThrow(() -> new ExpenceNotFoundException(id));
    }

    public ExpenceResponse create(ExpenceRequest expenceRequest){
        Expence expence = new Expence();
        expence.setAmount(expenceRequest.amount());
        expence.setComment(expenceRequest.comment());

        Expence saved = expenceRepository.save(expence);
        return fromExpenceToResponse(saved);
    }

    public void deleteById(Long id){
        expenceRepository.deleteById(id);
    }
}
