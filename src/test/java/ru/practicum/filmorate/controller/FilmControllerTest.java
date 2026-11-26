//package ru.practicum.filmorate.controller;
//
//import org.junit.jupiter.api.Test;
//import ru.practicum.filmorate.exception.ValidationException;
//import ru.practicum.filmorate.model.Film;
//
//import java.time.LocalDate;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class FilmControllerTest {
//
//    private final FilmController controller = new FilmController();
//
//    private Film validFilm() {
//        Film f = new Film();
//        f.setName("Name");
//        f.setDescription("Desc");
//        f.setReleaseDate(LocalDate.of(2000, 1, 1));
//        f.setDuration(120);
//        return f;
//    }
//
//    @Test
//    void createValidFilm() {
//        assertNotNull(controller.create(validFilm()).getId());
//    }
//
//    @Test
//    void rejectEmptyName() {
//        Film f = validFilm();
//        f.setName("");
//        assertThrows(ValidationException.class, () -> controller.create(f));
//    }
//
//    @Test
//    void rejectLongDescription() {
//        Film f = validFilm();
//        f.setDescription("a".repeat(201));
//        assertThrows(ValidationException.class, () -> controller.create(f));
//    }
//
//    @Test
//    void boundaryDescription200() {
//        Film f = validFilm();
//        f.setDescription("a".repeat(200));
//        assertDoesNotThrow(() -> controller.create(f));
//    }
//
//    @Test
//    void rejectOldReleaseDate() {
//        Film f = validFilm();
//        f.setReleaseDate(LocalDate.of(1895, 12, 27));
//        assertThrows(ValidationException.class, () -> controller.create(f));
//    }
//
//    @Test
//    void acceptBoundaryReleaseDate() {
//        Film f = validFilm();
//        f.setReleaseDate(LocalDate.of(1895, 12, 28));
//        assertDoesNotThrow(() -> controller.create(f));
//    }
//
//    @Test
//    void rejectNegativeDuration() {
//        Film f = validFilm();
//        f.setDuration(-1);
//        assertThrows(ValidationException.class, () -> controller.create(f));
//    }
//}