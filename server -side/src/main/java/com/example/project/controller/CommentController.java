package com.example.project.controller;
import com.example.project.dto.CommentDTO;
import com.example.project.model.Comment;
import com.example.project.service.CommentMapper;
import com.example.project.service.CommentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/Comment")
@CrossOrigin
public class CommentController {

        private final CommentMapper CommentMapper;
        private final CommentRepository CommentRepository;

        public CommentController(CommentRepository CommentRepository  , CommentMapper CommentMapper) {
            this.CommentRepository = CommentRepository;
            this.CommentMapper = CommentMapper;

        }

        @GetMapping("/getComment")

        public ResponseEntity<List<Comment>> getComment(){
            try{
                return new ResponseEntity<>(CommentRepository.findAll(), HttpStatus.OK);
            }
            catch (Exception e){
                return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            }
        }


    @GetMapping("/getCommentByBookId/{id}")
    public ResponseEntity<List<CommentDTO>> getCommentByBookId(@PathVariable long id) {
        try {
            List<CommentDTO> c = CommentMapper.CommentToDTO(CommentRepository.findCommentByBookId(id));
            if (c == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(c, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

@GetMapping("/getCommentById/{id}")
public ResponseEntity<Comment> getCommentById(@PathVariable long id){
    try{
        Comment c = CommentRepository.findById(id).orElse(null);
        if(c==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(c,HttpStatus.OK);
    }
    catch(Exception e){
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
@PostMapping("/CreateComment")
public ResponseEntity<Comment> CreateComment(@RequestBody Comment c){
    try{
        Comment newComment = CommentRepository.save(c);
        return new ResponseEntity<>(newComment, HttpStatus.CREATED);
    }
    catch(Exception e){
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
@PutMapping("/updateComment/{id}")
public ResponseEntity<Comment> updateComment(@PathVariable long id,@RequestBody Comment c) {
    try {
        Comment c1 = CommentRepository.findById(id).orElse(null);
        if (c1 == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        c1.setContent(c.getContent());
        c1.setBook(c.getBook());
        c1.setDate(c.getDate());
        c1.setUser(c.getUser());

        CommentRepository.save(c1);
        return new ResponseEntity<>(HttpStatus.OK);

    } catch (Exception e) {
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
@DeleteMapping("/deleteComment/{id}")
public ResponseEntity deleteComment(@PathVariable long id) {
    try {
        CommentRepository.deleteById(id);
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    } catch (Exception e) {
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}}








