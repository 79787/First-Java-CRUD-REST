package edu.vistula.customers;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:customers-test;DB_CLOSE_DELAY=-1","spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
class CustomerApiTest {
    @Autowired MockMvc api; @Autowired CustomerRepository repository; @Autowired ObjectMapper json;
    @BeforeEach void clear() { repository.deleteAll(); }
    long create(String first,String last) throws Exception {
        var result=api.perform(post("/api/customers").contentType("application/json").content(json.writeValueAsString(new CustomerRequest(first,last,"demo@example.com"))))
            .andExpect(status().isCreated()).andExpect(header().exists("Location")).andReturn();
        return json.readTree(result.getResponse().getContentAsString()).get("id").asLong();
    }
    @Test void completeLifecycleUsesActualIds() throws Exception {
        api.perform(get("/api/customers")).andExpect(status().isOk()).andExpect(content().json("[]"));
        long id=create("John","Smith");
        api.perform(get("/api/customers/"+id)).andExpect(status().isOk()).andExpect(jsonPath("$.firstName").value("John"));
        api.perform(put("/api/customers/"+id).contentType("application/json").content("{\"firstName\":\"Jane\",\"lastName\":\"Brown\",\"email\":\"jane@example.com\"}"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.firstName").value("Jane"));
        api.perform(delete("/api/customers/"+id)).andExpect(status().isNoContent()).andExpect(content().string(""));
        api.perform(get("/api/customers/"+id)).andExpect(status().isNotFound());
        assertThat(repository.count()).isZero();
    }
    @Test void nameFilterIsCaseInsensitiveAndMatchesEitherName() throws Exception {
        create("John","Smith"); create("Alice","Johnson"); create("Beth","Brown");
        api.perform(get("/api/customers").param("name","JOHN")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2));
        api.perform(get("/api/customers").param("name","missing")).andExpect(content().json("[]"));
        api.perform(get("/api/customers").param("name"," ")).andExpect(jsonPath("$.length()").value(3));
    }
    @Test void invalidInputAndMalformedJsonReturn400WithoutSaving() throws Exception {
        api.perform(post("/api/customers").contentType("application/json").content("{\"firstName\":\" \",\"lastName\":\"Smith\",\"email\":\"bad\"}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.email").exists());
        api.perform(post("/api/customers").contentType("application/json").content("{" )).andExpect(status().isBadRequest());
        api.perform(post("/api/customers").contentType("application/json").content("{}" )).andExpect(status().isBadRequest());
        assertThat(repository.count()).isZero();
    }
    @Test void missingUpdateAndDeleteReturn404() throws Exception {
        api.perform(put("/api/customers/999999").contentType("application/json").content("{\"firstName\":\"A\",\"lastName\":\"B\",\"email\":\"a@example.com\"}" )).andExpect(status().isNotFound());
        api.perform(delete("/api/customers/999999")).andExpect(status().isNotFound());
        api.perform(get("/api/customers/not-a-number")).andExpect(status().isBadRequest());
    }
    @Test void infoAndWebInterfaceArePublic() throws Exception {
        api.perform(get("/api/info")).andExpect(status().isOk()).andExpect(jsonPath("$.studentId").value("79787"));
        api.perform(get("/index.html")).andExpect(status().isOk());
    }
}
