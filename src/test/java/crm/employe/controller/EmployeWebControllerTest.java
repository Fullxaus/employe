package crm.employe.controller;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import crm.employe.service.EmployeService;
import crm.work.Application;
import java.math.BigDecimal;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(classes = Application.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@DisplayName("Веб-интерфейс HTML")
class EmployeWebControllerTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private EmployeService employeService;

  @Test
  @DisplayName("GET /employees отдаёт HTML со страницей сотрудников")
  void indexReturnsHtml() throws Exception {
    mockMvc
        .perform(get("/employees"))
        .andExpect(status().isOk())
        .andExpect(content().contentType("text/html;charset=UTF-8"))
        .andExpect(content().string(containsString("Сотрудники")))
        .andExpect(content().string(containsString("Новый сотрудник")));
  }

  @Test
  @DisplayName("POST форма добавления → редирект на /employees и имя в списке")
  void createViaFormRedirectsAndShowsName() throws Exception {
    mockMvc
        .perform(
            post("/employees")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("name", "WebUser")
                .param("salary", "88000"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/employees"));

    mockMvc
        .perform(get("/employees"))
        .andExpect(status().isOk())
        .andExpect(content().string(containsString("WebUser")))
        .andExpect(content().string(containsString("88000")));
  }

  @Test
  @DisplayName("POST смена зарплаты и удаление через веб-маршруты")
  void updateSalaryAndDeleteViaWeb() throws Exception {
    var saved = employeService.create("ToEdit", BigDecimal.valueOf(1000));
    UUID id = saved.getId();

    mockMvc
        .perform(
            post("/employees/{id}/salary", id)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .param("salary", "2000"))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/employees"));

    mockMvc.perform(get("/employees")).andExpect(content().string(containsString("2000")));

    mockMvc
        .perform(post("/employees/{id}/delete", id))
        .andExpect(status().is3xxRedirection())
        .andExpect(redirectedUrl("/employees"));

    mockMvc
        .perform(get("/employees"))
        .andExpect(content().string(containsString("Пока нет записей")));
  }

  @Test
  @DisplayName("Кириллица в имени через форму сохраняется")
  void cyrillicNameInForm() throws Exception {
    mockMvc
        .perform(
            post("/employees")
                .characterEncoding("UTF-8")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED_VALUE + ";charset=UTF-8")
                .param("name", "Иван Петров")
                .param("salary", "60000"))
        .andExpect(status().is3xxRedirection());

    mockMvc.perform(get("/employees")).andExpect(content().string(containsString("Иван Петров")));
  }
}
