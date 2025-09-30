package com.dreamaway.api.service.implementations;

import com.dreamaway.api.service.interfaces.IReferenceDataService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

@Service
public class ReferenceDataService implements IReferenceDataService {

    @Override
    public List<Map<String, Object>> getCountries() {
        try{
            ObjectMapper objectMapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream("/reference-data/countries.json");
            return objectMapper.readValue(is, new TypeReference<List<Map<String, Object>>>() {
            });
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
