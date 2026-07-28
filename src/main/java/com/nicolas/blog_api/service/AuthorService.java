package com.nicolas.blog_api.service;

import com.nicolas.blog_api.dto.AuthorDTO;
import com.nicolas.blog_api.model.Author;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.nicolas.blog_api.repository.AuthorRepository;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<AuthorDTO> getAllAuthors() {
        List<Author> authors = authorRepository.findAll();

        List<AuthorDTO> authorDTOs = new ArrayList<>();

        for (Author author : authors) {
            authorDTOs.add(AuthorDTO.fromEntity(author));
        }

        return authorDTOs;
    }

    public AuthorDTO getAuthorById(Long id) {
        Optional<Author> author = authorRepository.findById(id);

        if (author.isPresent()) {
            return AuthorDTO.fromEntity(author.get());
        }

        return null;
    }

    public AuthorDTO createAuthor(AuthorDTO authorDTO) {
        Author author = authorDTO.toEntity();

        Author savedAuthor = authorRepository.save(author);

        return AuthorDTO.fromEntity(savedAuthor);
    }

    public AuthorDTO updateAuthor(Long id, AuthorDTO authorDTO) {
        Optional<Author> existingAuthor = authorRepository.findById(id);

        if (existingAuthor.isPresent()) {
            Author author = existingAuthor.get();

            author.setName(authorDTO.getName());
            author.setEmail(authorDTO.getEmail());

            Author updatedAuthor = authorRepository.save(author);

            return AuthorDTO.fromEntity(updatedAuthor);
        }

        return null;
    }

    public boolean deleteAuthor(Long id) {
        Optional<Author> author = authorRepository.findById(id);

        if (author.isPresent()) {
            authorRepository.deleteById(id);
            return true;
        }

        return false;
    }
}