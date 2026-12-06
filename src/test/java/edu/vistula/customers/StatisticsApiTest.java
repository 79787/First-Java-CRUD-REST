package edu.vistula.customers;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:customers-test;DB_CLOSE_DELAY=-1","spring.jpa.hibernate.ddl-auto=create-drop"}) @AutoConfigureMockMvc
class StatisticsApiTest {
    @Autowired MockMvc api; @Autowired CustomerRepository repository;
    @BeforeEach void clear() { repository.deleteAll(); }
    @Test void countChangesWithSharedData() throws Exception {
        api.perform(get("/api/customers/statistics")).andExpect(status().isOk()).andExpect(jsonPath("$.totalCustomers").value(0)).andExpect(jsonPath("$.contributorStudentId").isString());
        Customer c=repository.save(new Customer(new CustomerRequest("Test","Customer","test@example.com")));
        api.perform(get("/api/customers/statistics")).andExpect(status().isOk()).andExpect(jsonPath("$.totalCustomers").value(1));
        api.perform(delete("/api/customers/"+c.getId())).andExpect(status().isNoContent());
        api.perform(get("/api/customers/statistics")).andExpect(status().isOk()).andExpect(jsonPath("$.totalCustomers").value(0));
    }
}
