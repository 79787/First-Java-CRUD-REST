# Verification evidence

Actual local Spring Boot application and HTTP responses captured on6 December2026.

| Screenshot | Evidence |
| --- | --- |
| 01-local-application.jpg | Running GUI and customer persisted in H2 |
| 02-info.jpg | GET /api/info,200 and student79787 |
| 03-post-201.jpg | POST,201 and generated ID/Location |
| 04-get-200.jpg | GET all customers,200 |
| 05-get-by-id.jpg | GET actual customer ID,200 |
| 06-filter.jpg | Name filter,200 |
| 07-put-200.jpg | PUT actual customer ID,200 |
| 08-statistics.jpg | Dynamic statistics,200 and contributor79792 |
| 09-delete-204.jpg | DELETE,204 empty response |
| 10-error-404.jpg | GET deleted customer,404 |
| 11-error-400.jpg | Invalid input,400 JSON validation errors |

Screenshots use the included browser REST verification client. Select a request to inspect its actual captured input/output and timestamp. Run full verification executes10 HTTP checks against the application. Statistics was checked again after setting the supplied partner ID79792.

Automated final build:6 integration tests passed;0 failures;0 errors;0 skipped. The final normal Maven build includes the statistics endpoint directly, with no extra build profile required. Test data uses a separate in-memory database.

PR links must be copied from the actual GitHub history; screenshots and local test results do not prove a PR was merged.
