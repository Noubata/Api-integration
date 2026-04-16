package com.apiintegration.apiintegrationdataprocessing.service;

import beny.apiintegrationdataprocessing.dtos.response.GenderResponse;
import beny.apiintegrationdataprocessing.exception.NullGenderNameOrCountException;
import beny.apiintegrationdataprocessing.service.ApiIntegrationService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class ApiIntegrationServiceTest {


    private final ApiIntegrationService apiIntegrationService;

    public ApiIntegrationServiceTest(ApiIntegrationService apiIntegrationService) {
        this.apiIntegrationService = apiIntegrationService;
    }

    @Test
    void testThatApiIntegrationServiceReturnsSuccess(){
        String name ="adedotun";
        GenderResponse apiResponse = apiIntegrationService.genderize(name);
        assertNotNull(apiResponse);
        assertEquals("male",apiResponse.getGender());
        assertTrue(apiResponse.getIs_confident());
    }

    @Test
    void testThatApiIntegrationServiceReturnsErrorIfRequestIsHasNoPrediction(){
        String name ="adedotun";
        assertThrows(NullGenderNameOrCountException.class,()->apiIntegrationService.genderize(name));
    }

}