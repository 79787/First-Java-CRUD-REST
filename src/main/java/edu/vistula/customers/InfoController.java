package edu.vistula.customers;
import org.springframework.web.bind.annotation.*;
@RestController
public class InfoController {
    @GetMapping("/api/info") public ApplicationInfo info() { return new ApplicationInfo("79787","Customer Manager REST","1.0.0"); }
    public record ApplicationInfo(String studentId,String applicationName,String version) {}
}
