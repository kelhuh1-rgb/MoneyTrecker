package Money.MoneyTrecker.controller;

import Money.MoneyTrecker.dto.ExpenceRequest;
import Money.MoneyTrecker.dto.ExpenceResponse;
import Money.MoneyTrecker.repository.ExpenceRepository;
import Money.MoneyTrecker.service.ExpenceService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/responce")
@Validated
public class ExpenceController {
    private final ExpenceService expenceService;

    public ExpenceController(ExpenceService expenceService){
        this.expenceService = expenceService;
    }

    @GetMapping
    public ResponseEntity<Page<ExpenceResponse>> getAll(@PageableDefault(size=10 ,sort="id")Pageable pageable){
        return ResponseEntity.ok(expenceService.getAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenceResponse> getById(@Positive @PathVariable Long id){
        return ResponseEntity.ok(expenceService.getById(id));
    }


    @PostMapping("/post")
    public ResponseEntity<ExpenceResponse> create(@Valid @RequestBody ExpenceRequest expenceRequest){
        return  ResponseEntity.ok(expenceService.create(expenceRequest));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteById(@Positive @PathVariable Long id){
        expenceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
