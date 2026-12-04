package Money.MoneyTrecker.service;

import Money.MoneyTrecker.dto.BalanceRequest;
import Money.MoneyTrecker.dto.BalanceResponse;
import Money.MoneyTrecker.exception.BalanceNotFoundException;
import Money.MoneyTrecker.model.Balance;
import Money.MoneyTrecker.repository.BalanceRepository;
import org.springframework.stereotype.Service;

@Service
public class BalanceService {
    private final BalanceRepository balanceRepository;

    public BalanceService(BalanceRepository balanceRepository){
        this.balanceRepository = balanceRepository;
    }


    public BalanceResponse getById(long id){
        return balanceRepository.findById(id)
                .map(balance -> new BalanceResponse(balance.getId(), balance.getAmount(), balance.getCurrency()))
                .orElseThrow(() -> new BalanceNotFoundException(id));    
    }

    public BalanceResponse create(BalanceRequest balanceRequest){
        Balance balance = new Balance();
        balance.setAmount(balanceRequest.amount());
        balance.setCurrency(balanceRequest.currency());

        Balance saved = balanceRepository.save(balance);
        return fromBalanceToResponse(saved);
    }

    public void delete(long id){
        balanceRepository.deleteById(id);
    }


    public BalanceResponse fromBalanceToResponse(Balance balance){
        return new BalanceResponse(balance.getId(), balance.getAmount(), balance.getCurrency());
    }
}
