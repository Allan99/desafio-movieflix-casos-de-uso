package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.GenreDTO;
import com.devsuperior.movieflix.entities.Genre;
import com.devsuperior.movieflix.repositories.GenreRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GenreService {

    @Autowired
    private GenreRepository repository;

    private ModelMapper modelMapper = new ModelMapper();

    @Transactional(readOnly = true)
    public List<GenreDTO> findAll(){
        List<Genre> genre = repository.findAll();
        return genre
                .stream()
                .map(g -> modelMapper.map(g, GenreDTO.class))
                .toList();
    }
}
