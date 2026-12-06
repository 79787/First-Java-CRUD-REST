package edu.vistula.customers;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) { this.service=service; }
    @GetMapping public List<CustomerResponse> all(@RequestParam(required=false) String name) { return service.list(name); }
    @GetMapping("/{id}") public CustomerResponse one(@PathVariable long id) { return service.get(id); }
    @PostMapping public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerRequest input) {
        var result=service.create(input);
        return ResponseEntity.created(URI.create("/api/customers/"+result.id())).body(result);
    }
    @PutMapping("/{id}") public CustomerResponse update(@PathVariable long id,@Valid @RequestBody CustomerRequest input) { return service.update(id,input); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id); return ResponseEntity.noContent().build();
    }
}
