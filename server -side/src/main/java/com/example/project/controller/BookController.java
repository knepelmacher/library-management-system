package com.example.project.controller;
import com.example.project.dto.BookDTO;
import com.example.project.model.Book;
import com.example.project.model.Lend;
import com.example.project.service.BookMapper;
import com.example.project.service.BookRepository;
import com.example.project.service.LendMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/Book")
@CrossOrigin
public class BookController {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    public BookController(BookRepository bookRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
    }

    @GetMapping("/getBooks")

    public ResponseEntity<List<Book>> getBooks(){
        try{
            return new ResponseEntity<>(bookRepository.findAll(), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getBooks2")

    public ResponseEntity<List<BookDTO>> getBooks2(){
        try{
            return new ResponseEntity<>(bookMapper.BookToDTO(bookRepository.findAll()), HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getBooks3")

    public ResponseEntity<List<BookDTO>> getBooks3(){
        try{

           List<Book> b = bookRepository.findAll();
           List<BookDTO> bookDTOS = new ArrayList<>();
           boolean flag = true;
           for(Book book : b){
               flag = true;
               for (Lend l: book.getLends()){
                   if(l.getReturnDate() ==null){
                       flag = false;
                   }
               }
               if(flag || book.getLends().size()==0){
                   bookDTOS.add(bookMapper.toDTO(book));
               }
           }
            return new ResponseEntity<>(bookDTOS, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getBooks4")
    public ResponseEntity<List<BookDTO>> getBooks4(){
        try{

            List<Book> b = bookRepository.findAll();
            List<BookDTO> bookDTOS = new ArrayList<>();
            boolean flag = true;
            for(Book book : b){
                flag = true;
                for (Lend l: book.getLends()){
                    if(l.getReturnDate() ==null){
                        flag = false;
                    }
                }
                if(!flag || book.getLends().size() > 0){
                    bookDTOS.add(bookMapper.toDTO(book));
                }
            }
            return new ResponseEntity<>(bookDTOS, HttpStatus.OK);
        }
        catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    @GetMapping("/getBookById/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable long id){
        try{
            Book b = bookRepository.findById(id).orElse(null);
            if(b==null){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return new ResponseEntity<>(b,HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PostMapping("/CreateBook")
    public ResponseEntity<Book> CreateBook(@RequestBody Book b){
        try{
            Book newBook = bookRepository.save(b);
            return new ResponseEntity<>(newBook, HttpStatus.CREATED);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/updateBook/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable long id,@RequestBody Book b) {
        try {
            Book b1 = bookRepository.findById(id).orElse(null);
            if (b1 == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            b1.setAuthor(b.getAuthor());
            b1.setCategory(b.getCategory());
            b1.setComment(b.getComment());
            b1.setImage(b.getImage());
            b1.setLends(b.getLends());
            b1.setPageCount(b.getPageCount());
            b1.setSummary(b.getSummary());
            b1.setTitle(b.getTitle());

            bookRepository.save(b1);
            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity deleteBook(@PathVariable long id){
        try{
            bookRepository.deleteById( id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/BooksByTitles/{title}")
    public ResponseEntity<List<Book>> BooksByTitle(@PathVariable String title) {
        try {
            List<Book> b = bookRepository.findBooksByTitleContains(title);
            return new ResponseEntity<>(b, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    }



