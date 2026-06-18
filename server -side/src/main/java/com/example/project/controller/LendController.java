package com.example.project.controller;

import com.example.project.dto.LendDTO;
import com.example.project.model.Book;
import com.example.project.model.Comment;
import com.example.project.model.Lend;
import com.example.project.service.LendMapper;
import com.example.project.service.LendRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/Lend")
@CrossOrigin
public class LendController {
    private final LendRepository LendRepository;
    private final LendMapper LendMapper;

    public LendController(LendRepository lendRepository, LendMapper lendMapper) {
        LendRepository = lendRepository;
        LendMapper = lendMapper;
    }

    @GetMapping("/getLend")

    public ResponseEntity<List<Lend>> getLend(){
        try{
            return new ResponseEntity<>(LendRepository.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getLendById/{id}")
    public ResponseEntity<Lend> getLendById(@PathVariable long id){
        try{
            Lend l = LendRepository.findById(id).orElse(null);
            if(l==null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(l,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getLendByUserId/{id}")
    public ResponseEntity<List<LendDTO>> getLendByUserId(@PathVariable long id){
        try{
            List<LendDTO> l = null;
            l = LendMapper.LendToDTO( LendRepository.findByUserId(id));
            if(l==null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(l,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/CreateLend")
    public ResponseEntity<LendDTO> CreateLend(@RequestBody Lend l){
        try{
            LendDTO newLend = LendMapper.toDTO(LendRepository.save(l));
            return new ResponseEntity<>(newLend, HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/updateLend/{id}")
    public ResponseEntity<Lend> updateLend(@PathVariable long id,@RequestBody Lend l) {
        try {

            Lend l1 = LendRepository.findByBookId(id);
            if (l1 == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            else {
                l1.setReturnDate(l.getReturnDate());
                LendRepository.save(l1);
                return new ResponseEntity<>(HttpStatus.OK);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @DeleteMapping("/deleteLend/{id}")
    public ResponseEntity deleteLend(@PathVariable Long id){
        try{
            LendRepository.deleteById(id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}



