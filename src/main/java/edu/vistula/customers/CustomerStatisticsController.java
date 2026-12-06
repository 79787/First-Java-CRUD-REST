package edu.vistula.customers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerStatisticsController {
    private final CustomerService service;

    public CustomerStatisticsController(CustomerService service) {
        this.service = service;
    }

    @GetMapping("/api/customers/statistics")
    public Statistics statistics() {
        return new Statistics(service.count(), "79792");
    }

    public record Statistics(long totalCustomers, String contributorStudentId) {}
}
