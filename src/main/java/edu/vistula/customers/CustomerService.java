package edu.vistula.customers;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service @Transactional(readOnly=true)
public class CustomerService {
    private final CustomerRepository repository;
    public CustomerService(CustomerRepository repository) { this.repository=repository; }
    public List<CustomerResponse> list(String name) {
        String filter=name==null?"":name.strip();
        var rows=filter.isEmpty()?repository.findAll(Sort.by("id")):
            repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrderByIdAsc(filter,filter);
        return rows.stream().map(CustomerResponse::from).toList();
    }
    private Customer existing(long id) { return repository.findById(id).orElseThrow(()->new CustomerNotFound(id)); }
    public CustomerResponse get(long id) { return CustomerResponse.from(existing(id)); }
    @Transactional public CustomerResponse create(CustomerRequest input) { return CustomerResponse.from(repository.save(new Customer(input))); }
    @Transactional public CustomerResponse update(long id, CustomerRequest input) {
        Customer row=existing(id); row.replace(input); return CustomerResponse.from(repository.save(row));
    }
    @Transactional public void delete(long id) { repository.delete(existing(id)); }
    public long count() { return repository.count(); }
}
class CustomerNotFound extends RuntimeException {
    CustomerNotFound(long id) { super("Customer with ID "+id+" was not found."); }
}
