package beny.apiintegrationdataprocessing.service;

import beny.apiintegrationdataprocessing.dtos.response.GenderResponse;

public interface ApiIntegrationService {
    GenderResponse genderize(String name);
}
