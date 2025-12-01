package com.example.demo.service;

import com.example.demo.domain.Category;
import com.example.demo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public Category create(Category c){
        return categoryRepository.save(c);
    }
    public List<Category> all(){return categoryRepository.findAll();}
    public Optional<Category> byId(Long id){return categoryRepository.findById(id);}
    public void delete(Long id){categoryRepository.deleteById(id);}
}
<<<<<<< HEAD

=======
>>>>>>> 56deec7a31e78eee7bba4f1e09ac6ada426ddff5
