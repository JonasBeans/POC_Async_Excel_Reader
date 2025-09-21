package be.sandbox.poc_async_excel_reader.domain.books.controller;

import lombok.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("books")
public class BookController {

    @GetMapping("/all")
    public String getAllBooks() {
        return "books";
    }

    @PostMapping("/upload/excel")
    public ResponseEntity uploadBooksExcel(@RequestParam("file") MultipartFile file, @RequestParam("fileType") @NonNull String fileType) {
        // Logic to process the uploaded Excel file
        return ResponseEntity.ok().build();
    }
}
