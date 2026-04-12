package com.example.springbootmvc;
import com.example.springbootmvc.Controller.UserController;
import com.example.springbootmvc.Model.UserDto;
import com.example.springbootmvc.Service.UserService;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
public class UserDtoControllerTest {

    @MockitoBean
    private UserService userService;
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void createUser_shouldReturn201() throws Exception {

        var user = new UserDto(0L,"dima","dima@mail.ru",20);
        when(userService.createUser(any())).thenReturn(user);

        String jsonUser = objectMapper.writeValueAsString(user);

        mockMvc.perform(post("/User")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonUser))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("dima"));

    }

    @Test
    void getById_shouldReturn200() throws Exception {

        var user = new UserDto(0L,"dima","dima@mail.ru",20);

        when(userService.getByUserId(0L)).thenReturn(ResponseEntity.ok(user));

        mockMvc.perform(get("/User/0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("dima"));

    }


}
