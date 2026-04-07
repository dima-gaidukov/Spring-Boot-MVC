package com.example.springbootmvc;


import com.example.springbootmvc.Controller.PetController;
import com.example.springbootmvc.Model.Pet;
import com.example.springbootmvc.Service.PetService;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import com.example.springbootmvc.Controller.UserController;
import com.example.springbootmvc.Model.User;
import com.example.springbootmvc.Service.UserService;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PetController.class)
public class PetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PetService petService;

    @MockitoBean
    private UserService userService;


    @Test
    void createPet_ShouldReturn201() throws Exception {

        var user = new User(0L,"dima","dima@mail.ru",20);
        when(userService.createUser(any())).thenReturn(user);

        Pet pet = new Pet(0L,"Tuzik",0L);

        when(petService.createPet(any(Pet.class),any())).thenReturn(pet);

        String petJson = objectMapper.writeValueAsString(pet);
        mockMvc.perform(post("/pet")
                .content(petJson)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Tuzik"))
                .andExpect(jsonPath("$.UserId").value(0L));
    }

    @Test
    void deletePet_ShouldReturn204() throws Exception {

        var user = new User(0L,"dima","dima@mail.ru",20);
        when(userService.createUser(any())).thenReturn(user);

        Pet pet = new Pet(0L,"Tuzik",0L);

        doNothing().when(petService).deletePet(any(), any());
        String petJson = objectMapper.writeValueAsString(pet);
        mockMvc.perform(delete("/pet/0")
                        .param("userId","0")
                .content(petJson)
                .content(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(status().isNoContent());



    }

}
