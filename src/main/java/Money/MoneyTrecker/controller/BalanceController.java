package Money.MoneyTrecker.controller;

import Money.MoneyTrecker.dto.BalanceRequest;
import Money.MoneyTrecker.dto.BalanceResponse;
import Money.MoneyTrecker.dto.UserRequest;
import Money.MoneyTrecker.service.BalanceService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/v1/balances")
public class BalanceController {

    private final BalanceService balanceService;

    public BalanceController(BalanceService balanceService){
        this.balanceService = balanceService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BalanceResponse> getById(@PathVariable @Positive long id){
        return ResponseEntity.ok(balanceService.getById(id));
    }

    @PostMapping("/post")
    public ResponseEntity<BalanceResponse> create(@Valid @RequestBody BalanceRequest balanceRequest){
        return ResponseEntity.ok(balanceService.create(balanceRequest));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id){
        balanceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
