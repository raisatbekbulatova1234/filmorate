//package ru.practicum.filmorate.controller;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//class FilmControllerValidationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    // ---------- happy path ----------
//
//    @Test
//    void createValidFilm() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {
//                                  "name": "nisi eiusmod",
//                                  "description": "adipisicing",
//                                  "releaseDate": "1967-03-25",
//                                  "duration": 100
//                                }
//                                """))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").exists())
//                .andExpect(jsonPath("$.name").value("nisi eiusmod"))
//                .andExpect(jsonPath("$.description").value("adipisicing"))
//                .andExpect(jsonPath("$.releaseDate").value("1967-03-25"))
//                .andExpect(jsonPath("$.duration").value(100));
//    }
//
//    // ---------- name ----------
//
//    @Test
//    void rejectBlankName() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"","description":"Description","releaseDate":"1900-03-25","duration":200}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void rejectNullName() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"description":"Description","releaseDate":"1900-03-25","duration":200}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    // ---------- description ----------
//
//    @Test
//    void acceptDescriptionExactly200() throws Exception {
//        String desc = "a".repeat(200);
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"%s","releaseDate":"2000-01-01","duration":120}
//                                """.formatted(desc)))
//                .andExpect(status().isOk());
//    }
//
//    @Test
//    void rejectDescription201() throws Exception {
//        String desc = "a".repeat(201);
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"%s","releaseDate":"2000-01-01","duration":120}
//                                """.formatted(desc)))
//                .andExpect(status().isBadRequest());
//    }
//
//    // ---------- releaseDate ----------
//
//    @Test
//    void acceptBoundaryReleaseDate() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"Desc","releaseDate":"1895-12-28","duration":120}
//                                """))
//                .andExpect(status().isOk());
//    }
//
//    @Test
//    void rejectReleaseDateBeforeCinemaBirthday() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"Desc","releaseDate":"1895-12-27","duration":120}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void rejectNullReleaseDate() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"Desc","duration":120}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    // ---------- duration ----------
//
//    @Test
//    void rejectNegativeDuration() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"Desc","releaseDate":"1980-03-25","duration":-200}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void rejectZeroDuration() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"Desc","releaseDate":"1980-03-25","duration":0}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    @Test
//    void rejectNullDuration() throws Exception {
//        mockMvc.perform(post("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {"name":"Name","description":"Desc","releaseDate":"1980-03-25"}
//                                """))
//                .andExpect(status().isBadRequest());
//    }
//
//    // ---------- update ----------
//
//    @Test
//    void updateUnknownFilmReturns404() throws Exception {
//        mockMvc.perform(put("/films")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("""
//                                {
//                                  "id": 9999,
//                                  "name": "Film Updated",
//                                  "releaseDate": "1989-04-17",
//                                  "description": "New film update decription",
//                                  "duration": 190
//                                }
//                                """))
//                .andExpect(status().isNotFound());
//    }
//}