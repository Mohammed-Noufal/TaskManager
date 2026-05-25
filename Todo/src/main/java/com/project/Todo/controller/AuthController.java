package com.project.Todo.controller;

import com.project.Todo.model.User;
import com.project.Todo.repository.UserRepository;
import com.project.Todo.service.UserService;
import com.project.Todo.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor // auto instantiate when parameter is needed instead of giving multiple autowired
public class AuthController
{
    private final UserRepository userepo;
    private final UserService userser;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwt;
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String,String> body)
    {

        //Registration Process
        //1.check an email address is valid or not(present in DB  or not) by using userepo check

        String email= body.get("email"); //retrive from Map
        String password = body.get("password");
        password = passwordEncoder.encode(password);

        if(userepo.findByEmail(email).isPresent())
        {
            return  ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }
        //2.If not registered(a new User) create a User with the help of userser and push it in DB
        //in createUser() it need User type parameter but here only we have email,password(String) so we use builder
        userser.createUser(User.builder().email(email).password(password).build());
        return new ResponseEntity<>("Sucessfully Registered",HttpStatus.CREATED);

    }
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String,String> body)
    {
        String email= body.get("email");
        String password = body.get("password");

        var userOps = userepo.findByEmail(email);
        if(userOps.isEmpty())
        {
            return new ResponseEntity<>("User not Registered",HttpStatus.UNAUTHORIZED);
        }
        User user = userOps.get();
        if(!passwordEncoder.matches(password,user.getPassword()))
        {
            return new ResponseEntity<>("Invalid User",HttpStatus.UNAUTHORIZED);
        }
        String token = jwt.generateToken(email);
        return ResponseEntity.ok(Map.of("token",token));

    }

}
