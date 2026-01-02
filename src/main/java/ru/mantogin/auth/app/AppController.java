package ru.mantogin.auth.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
public class AppController {

    private Map<String, User> profiles = new HashMap<>();

    private Map<String, String> tokens = new HashMap<>();

    @PostMapping(value = "/auth/register", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> registerUser(@RequestBody User user) {

        System.out.printf("user: " + user + " registered");

        if (profiles.containsKey(user.login())) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
        profiles.put(user.login(), user);

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping(value = "/auth/login", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> login(@RequestHeader String login, @RequestHeader String password) {

        if (profiles.containsKey(login) && profiles.get(login).password().equals(password)) {
            String token = UUID.randomUUID().toString();
            tokens.put(token, login);
            return new ResponseEntity<>(token, HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @PostMapping(value = "/auth/logout", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> logout(@RequestHeader String token) {

        if (tokens.containsKey(token)) {
            tokens.remove(token);
            return new ResponseEntity<>(HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @GetMapping(value = "/auth/authorize", produces = MediaType.APPLICATION_JSON_VALUE)
//        public ResponseEntity<Void> authorize() {
    public ResponseEntity<Void> authorize(@RequestHeader String token, @RequestParam String uri) {

//        return new ResponseEntity<Void>(HttpStatus.OK);

        String[] splitUri = uri.split("/");
        if (tokens.containsKey(token)) {
            String login = tokens.get(token);
            if (login.equals(splitUri[splitUri.length - 1])) {
                return new ResponseEntity<Void>(HttpStatus.OK);
            }
        }

        return new ResponseEntity<Void>(HttpStatus.FORBIDDEN);
    }

    @GetMapping(value = "/profile/{login}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> readProfile(@PathVariable String login) {

        if (profiles.containsKey(login)) {
            return new ResponseEntity<User>(profiles.get(login), HttpStatus.OK);
        }
        return new ResponseEntity<User>((User)null, HttpStatus.NOT_FOUND);
    }

    @PutMapping(value = "/profile/{login}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> updateProfile(@PathVariable String login, @RequestBody User user) {

        if (profiles.containsKey(login)) {

            profiles.remove(login);
            profiles.put(user.login(), user);

            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
