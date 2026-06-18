package com.example.project.controller;

import com.example.project.model.Book;
import com.example.project.model.Category;
import com.example.project.service.BookRepository;
import com.example.project.service.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Category")
@CrossOrigin
public class CategoryController {
    private CategoryRepository CategoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        CategoryRepository = categoryRepository;
    }

    @GetMapping("/getCategory")

    public ResponseEntity<List<Category>> getCategory(){
        try{
            return new ResponseEntity<>(CategoryRepository.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getCategoryById/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable long id){
        try{
            Category c = CategoryRepository.findById(id).orElse(null);
            if(c==null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(c,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/CreateCategory")
    public ResponseEntity<Category> CreateCategory(@RequestBody Category c){
        try{
            Category newCategory = CategoryRepository.save(c);
            return new ResponseEntity<>(newCategory, HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/updateCategory/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable long id,@RequestBody Category c) {
        try {
            Category c1 = CategoryRepository.findById(id).orElse(null);
            if (c1 == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            c1.setColor(c.getColor());
            c1.setDescription(c.getDescription());
            c1.setBook(c.getBook());
            c1.setName(c.getName());

            CategoryRepository.save(c1);
            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/deleteCategory/{id}")
    public ResponseEntity deleteCategory(@PathVariable long id){
        try{
            CategoryRepository.deleteById( id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}





