package com.springboot.backend.controllers;
import com.springboot.backend.entities.User;
import com.springboot.backend.services.UserService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@CrossOrigin(origins = {"http://localhost:4200"}) // Permite solicitudes desde cualquier origen
@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService service;

    @GetMapping
    public List<User> list() {
        return service.findAll();
    }


    //Con Optional podemos comprobar si un valor esta o no vacio, así evitamos el NullPointerException
    @GetMapping("/{id}")
    public ResponseEntity<User> show(@PathVariable Long id) {
        Optional<User> userOptional = Optional.ofNullable(service.findById(id));
        if (userOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(userOptional.get());
        }

        return (ResponseEntity<User>) ResponseEntity.status(HttpStatus.NOT_FOUND);

    }


    //En Spring MVC, BindingResult sirve para recoger los errores de validación que ocurren cuando
    //el framework intenta vincular (bind) los datos del JSON (o formulario) a tu objeto Java y aplicar las anotaciones de validación (@NotNull, @Email, @Size, etc.).
    @PostMapping
    public ResponseEntity<?> create(@RequestBody User user, BindingResult result) {
        if(result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            result.getFieldErrors().forEach(err -> {
                errors.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
            });

            return ResponseEntity.badRequest().body(errors);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(user));
    }


    @PostMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user){
        Optional<User> userOptional = Optional.ofNullable(service.findById(id));
        if (userOptional.isPresent()) {
            User bdUser = userOptional.get();
            bdUser.setName(user.getName());
            bdUser.setLastname(user.getLastname());
            bdUser.setEmail(user.getEmail());
            bdUser.setUsername(user.getUsername());
            bdUser.setPassword(user.getPassword());
            return ResponseEntity.status(HttpStatus.OK).body(service.save(bdUser));
        }

        return (ResponseEntity<User>) ResponseEntity.status(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<User> delete(@PathVariable Long id) {
        Optional<User> userOptional = Optional.ofNullable(service.findById(id));
        if (userOptional.isPresent()) {
            service.deleteById(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return (ResponseEntity<User>) ResponseEntity.status(HttpStatus.NOT_FOUND);
    }




}
