package beny.apiintegrationdataprocessing.controller;

import beny.apiintegrationdataprocessing.dtos.response.ApiResponse;
import beny.apiintegrationdataprocessing.dtos.response.GenderResponse;
import beny.apiintegrationdataprocessing.model.ApiResponseStatus;
import beny.apiintegrationdataprocessing.service.ApiIntegrationService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@Validated
public class ApiIntegrationController {

    private final ApiIntegrationService apiIntegrationService;

    public ApiIntegrationController(ApiIntegrationService apiIntegrationService) {
        this.apiIntegrationService = apiIntegrationService;
    }

    @GetMapping({"/","","/api"})
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }

    @GetMapping("/api/classify")
    public ResponseEntity<ApiResponse<GenderResponse>>  genderize(@NotBlank(message = "Missing or empty name parameter")  @RequestParam String name){
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(ApiResponseStatus.SUCCESS,apiIntegrationService.genderize(name)));
    }
}
