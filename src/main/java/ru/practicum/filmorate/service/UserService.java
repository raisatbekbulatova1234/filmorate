package ru.practicum.filmorate.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.practicum.filmorate.exception.NotFoundException;
import ru.practicum.filmorate.model.User;
import ru.practicum.filmorate.storage.user.UserStorage;

import java.util.Collection;
import java.util.List;

@Slf4j
@Service
public class UserService {

    private final UserStorage userStorage;

    public UserService(UserStorage userStorage) {
        this.userStorage = userStorage;
    }

    public Collection<User> findAll() {
        return userStorage.getAll();
    }

    public User findById(Long id) {
        return userStorage.getById(id)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + id + " не найден"));
    }

    public User create(User user) {
        return userStorage.add(user);

    }

    public User update(User user) {
        userStorage.getById(user.getId())
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + user.getId() + " не найден"));
        return userStorage.update(user);
    }

    public void addFriend(Long userId, Long anotherUserId) {
        userStorage.getById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + userId + " не найден"));
        userStorage.getById(anotherUserId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + anotherUserId + " не найден"));
        userStorage.addFriend(userId, anotherUserId);
        log.debug("Пользователь {} добавился в друзья к пользователю {}", userId, anotherUserId);
    }


    public void removeFriend(Long userId, Long anotherUserId) {
        userStorage.getById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + userId + " не найден"));
        userStorage.getById(anotherUserId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + anotherUserId + " не найден"));
        userStorage.removeFriend(userId, anotherUserId);
        log.debug("Пользователь {} удалился из друзей пользователя {}", userId, anotherUserId);
    }

    public List<User> getCommonFriends(Long userId, Long otherUserId) {
        userStorage.getById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + userId + " не найден"));
        userStorage.getById(otherUserId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + otherUserId + " не найден"));
        return userStorage.getCommonFriends(userId, otherUserId);
    }

    public List<User> getFriends(Long userId) {
        userStorage.getById(userId)
                .orElseThrow(() -> new NotFoundException("Пользователь с id=" + userId + " не найден"));
        return userStorage.getFriends(userId);
    }
}

