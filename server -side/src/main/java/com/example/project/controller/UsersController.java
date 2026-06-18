package com.example.project.controller;
import com.example.project.dto.UserDTO;
import com.example.project.model.Lend;
import com.example.project.model.Users;
import com.example.project.service.UserMapper;
import com.example.project.service.UsersRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Users")
@CrossOrigin
public class UsersController {
    private final UserMapper userMapper;
    private final UsersRepository UsersRepository;
    public UsersController(UsersRepository usersRepository , UserMapper userMapper) {
        UsersRepository = usersRepository;
        this.userMapper = userMapper;
    }


    @GetMapping("/getUsers")

    public ResponseEntity<List<Users>> getUsers(){
        try{
            return new ResponseEntity<>(UsersRepository.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getUsersById/{id}")
    public ResponseEntity<Users> getUsersById(@PathVariable long id){
        try{
            Users u = UsersRepository.findById(id).orElse(null);
            if(u==null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(u,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getUsersById2/{id}")
    public ResponseEntity<UserDTO> getUsersById2(@PathVariable long id){
        try{
            UserDTO u = userMapper.toDTO(UsersRepository.findById(id).orElse(null));
            if(u==null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(u,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/CreateUsers")
    public ResponseEntity<UserDTO> CreateUsers(@RequestBody Users u){
        try{
            UserDTO newUsers = userMapper.toDTO(UsersRepository.save(u));
            return new ResponseEntity<>(newUsers, HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/updateUsers/{id}")
    public ResponseEntity<Users> updateUsers(@PathVariable long id,@RequestBody Lend l) {
        try {
            Users u1 =UsersRepository.findById(id).orElse(null);
            if (u1 == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            u1.setComment(u1.getComment());
            u1.setFirstName(u1.getFirstName());
            u1.setLastName(u1.getLastName());
            u1.setLend(u1.getLend());
            u1.setMail(u1.getMail());
            u1.setPassword(u1.getPassword());
            u1.setPhoneNumber(u1.getPhoneNumber());
            u1.setTz(u1.getTz());
            u1.setUserName(u1.getUserName());
            u1.setStatus(u1.getStatus());

            UsersRepository.save(u1);
            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/deleteUsers/{id}")
    public ResponseEntity deleteUsers(@PathVariable long id){
        try{
            UsersRepository.deleteById( id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/getUserByPasswordAndUserName")
    public ResponseEntity<UserDTO> getUserByPasswordAndUserName(@RequestBody Users U){
        try{
            UserDTO u = null;
            u = userMapper.toDTO(UsersRepository.findByPasswordAndUserName(U.getPassword(),U.getUserName()));
            if(u==null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(u,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
