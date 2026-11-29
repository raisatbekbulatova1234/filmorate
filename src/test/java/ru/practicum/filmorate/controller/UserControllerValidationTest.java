//package ru.practicum.filmorate.controller;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//class UserControllerValidationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    // ---------- happy path ----------
//
//    @Test
//    void createValidUser() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {
//                                  "login": "dolore",
//                                  "name": "Nick Name",
//                                  "email": "mail@mail.ru",
//                                  "birthday": "1946-08-20"
//                                }
//                                """))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").exists())
//                .andExpect(jsonPath("$.login").value("dolore"))
//                .andExpect(jsonPath("$.email").value("mail@mail.ru"))
//                .andExpect(jsonPath("$.name").value("Nick Name"))
//                .andExpect(jsonPath("$.birthday").value("1946-08-20"));
//    }
//
//    @Test
//    void emptyNameReplacedWithLogin() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {
//                                  "login": "common",
//                                  "email": "friend@common.ru",
//                                  "birthday": "2000-08-20"
//                                }
//                                """))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("common"));
//    }
//
//    // ---------- email ----------
//
//    @Test
//    void rejectEmailWithoutAt() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"login":"dolore","email":"mail.ru","birthday":"1980-08-20"}
//                                """))
//                .andExpect(status().isBadRequest())
//                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.error").exists());
//    }
//
//    @Test
//    void rejectEmailWithInvalidFormat() throws Exception {
//        // именно тот случай, о котором говорили: contains("@") пропускал, @Email — нет
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"login":"dolore","email":"это-неправильный?эмейл@","birthday":"1980-08-20"}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void rejectBlankEmail() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"login":"dolore","email":"","birthday":"1980-08-20"}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    // ---------- login ----------
//
//    @Test
//    void rejectLoginWithSpace() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"login":"dolore ullamco","email":"mail@mail.ru","birthday":"1980-08-20"}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void rejectBlankLogin() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"login":"","email":"mail@mail.ru","birthday":"1980-08-20"}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    // ---------- birthday ----------
//
//    @Test
//    void rejectFutureBirthday() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"login":"dolore","email":"mail@mail.ru","birthday":"2446-08-20"}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void rejectNullBirthday() throws Exception {
//        mockMvc.perform(post("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"login":"dolore","email":"mail@mail.ru"}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    // ---------- update ----------
//
//    @Test
//    void updateUnknownUserReturns404() throws Exception {
//        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders
//                        .put("/users")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {
//                                  "id": 9999,
//                                  "login": "doloreUpdate",
//                                  "name": "est adipisicing",
//                                  "email": "mail@yandex.ru",
//                                  "birthday": "1976-09-20"
//                                }
//                                """))
//                .andExpect(status().isNotFound());
//    }
//}