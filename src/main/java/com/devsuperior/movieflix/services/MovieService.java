package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository repository;

    private ModelMapper modelmapper = new ModelMapper();

    @Transactional(readOnly = true)
    public MovieDetailsDTO findById(Long id){
        Movie movie = repository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resource not found"));
        MovieDetailsDTO movieDetailsDTO = modelmapper.map(movie, MovieDetailsDTO.class);
        return movieDetailsDTO;
    }

    @Transactional(readOnly = true)
    public Page<MovieCardDTO> findAll(String genreId, Pageable pageable){
        Page<Movie> movies;
        if(!"0".equals(genreId)){
            movies = repository.searchMoviesByGenre(Long.parseLong(genreId), pageable);
        }else {
            movies = repository.searchMovies(pageable);
        }
        return movies.map(m -> modelmapper.map(m, MovieCardDTO.class));
    }


}
