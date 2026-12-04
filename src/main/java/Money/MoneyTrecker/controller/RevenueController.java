package Money.MoneyTrecker.controller;

import Money.MoneyTrecker.dto.RevenueRequest;
import Money.MoneyTrecker.dto.RevenueResponse;
import Money.MoneyTrecker.service.RevenueService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@Validated
@RequestMapping("api/v1/revenue")
public class RevenueController {
    private final RevenueService revenueService;

    public RevenueController(RevenueService revenueService){
        this.revenueService = revenueService;
    }

    @GetMapping
    public ResponseEntity<Page<RevenueResponse>> getAll(@PageableDefault(size=10, sort="id")Pageable pageable){
        return ResponseEntity.ok(revenueService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RevenueResponse> getById(@Positive @PathVariable Long id){
        return ResponseEntity.ok(revenueService.getById(id));
    }

    @PostMapping
    public ResponseEntity<RevenueResponse> create(@Valid @RequestBody RevenueRequest revenueRequest){
        return ResponseEntity.ok(revenueService.create(revenueRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@Positive @PathVariable Long id){
        revenueService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
