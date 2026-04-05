package crm.employe.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import crm.work.Application;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(classes = Application.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("REST API /api/employees")
class EmployeControllerTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;

  @Test
  @DisplayName("GET список пустой, затем POST создаёт сотрудника с 201")
  void createAndList() throws Exception {
    mockMvc
        .perform(get("/api/employees"))
        .andExpect(status().isOk())
        .andExpect(content().json("[]"));

    mockMvc
        .perform(
            post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Alice\",\"salary\":75000}"))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.name").value("Alice"))
        .andExpect(jsonPath("$.salary").value(75000))
        .andExpect(jsonPath("$.id").exists());

    mockMvc
        .perform(get("/api/employees"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1))
        .andExpect(jsonPath("$[0].name").value("Alice"));
  }

  @Test
  @DisplayName("PATCH зарплаты и DELETE")
  void updateSalaryAndDelete() throws Exception {
    MvcResult created =
        mockMvc
            .perform(
                post("/api/employees")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{\"name\":\"Bob\",\"salary\":50000}"))
            .andExpect(status().isCreated())
            .andReturn();

    JsonNode root = objectMapper.readTree(created.getResponse().getContentAsString());
    UUID id = UUID.fromString(root.get("id").asText());

    mockMvc
        .perform(
            patch("/api/employees/{id}/salary", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"salary\":52000}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.salary").value(52000));

    mockMvc.perform(delete("/api/employees/{id}", id)).andExpect(status().isNoContent());

    mockMvc
        .perform(get("/api/employees"))
        .andExpect(status().isOk())
        .andExpect(content().json("[]"));
  }

  @Test
  @DisplayName("PATCH несуществующего id → 404")
  void patchUnknownReturns404() throws Exception {
    UUID random = UUID.fromString("00000000-0000-4000-8000-000000000001");
    mockMvc
        .perform(
            patch("/api/employees/{id}/salary", random)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"salary\":1}"))
        .andExpect(status().isNotFound());
  }

  @Test
  @DisplayName("DELETE несуществующего id → 404")
  void deleteUnknownReturns404() throws Exception {
    UUID random = UUID.fromString("00000000-0000-4000-8000-000000000002");
    mockMvc.perform(delete("/api/employees/{id}", random)).andExpect(status().isNotFound());
  }

  @Test
  @DisplayName("POST с пустым именем → 400")
  void createInvalidReturns400() throws Exception {
    mockMvc
        .perform(
            post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"\",\"salary\":100}"))
        .andExpect(status().isBadRequest());
  }

  @Test
  @DisplayName("POST с отрицательной зарплатой → 400")
  void createNegativeSalaryReturns400() throws Exception {
    mockMvc
        .perform(
            post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"X\",\"salary\":-1}"))
        .andExpect(status().isBadRequest());
  }
}
