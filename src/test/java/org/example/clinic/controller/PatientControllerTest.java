package org.example.clinic.controller;

import org.example.clinic.TestData;
import org.example.clinic.dto.PatientResponse;
import org.example.clinic.service.PatientService;
import org.example.clinic.utils.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PatientController.class)
class PatientControllerTest {

    private static final String VALID_BODY = """
            {
                "firstName": "Ion",
                "lastName": "Popescu",
                "cnp": "5001011345676",
                "email": "ion@example.com",
                "phone": "0722123456",
                "birthDate": "2000-01-01"
            }
            """;

    private static final PatientResponse RESPONSE = new PatientResponse(1L, "Ion", "Popescu", TestData.VALID_CNP, "ion@example.com", "0722123456", LocalDate.of(2000, 1, 1));

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PatientService patientService;

    @Test
    void createShouldReturn201() throws Exception {
        when(patientService.create(any())).thenReturn(RESPONSE);

        mockMvc.perform(post("/api/patients").contentType(MediaType.APPLICATION_JSON).content(VALID_BODY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.lastName").value("Popescu"));
    }

    @Test
    void createShouldReturn400ForInvalidCNP() throws Exception {
        String invalidBody = VALID_BODY.replace("5001011345676", "5001011345670");

        mockMvc.perform(post("/api/patients").contentType(MediaType.APPLICATION_JSON).content(invalidBody))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.cnp").value("CNP is not valid"));
    }

    @Test
    void findByIdShouldReturn404() throws Exception {
        when(patientService.findById(99L)).thenThrow(new ResourceNotFoundException("Patient", 99L));

        mockMvc.perform(get("/api/patients/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Patient not found: 99"));
    }
}
