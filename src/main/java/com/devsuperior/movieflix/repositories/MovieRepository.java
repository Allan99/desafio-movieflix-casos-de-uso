package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.projections.UserDetailsProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query(nativeQuery = true, value = """
	SELECT * FROM (
	SELECT DISTINCT tb_movie.id, tb_movie.name
	FROM tb_movie
	INNER JOIN tb_movie_genre ON tb_movie_genre.movie_id = tb_movie.id
	WHERE (:genreIds IS NULL OR tb_movie_genre.movie_id IN (:genreIds))
	AND (LOWER(tb_movie.name) LIKE LOWER(CONCAT('%',:name,'%')))
	) AS tb_result
	""",
            countQuery = """
	SELECT COUNT(*) FROM (
	SELECT DISTINCT tb_movie.id, tb_movie.name
	FROM tb_movie
	INNER JOIN tb_movie_genre ON tb_movie_genre.movie_id = tb_movie.id
	WHERE (:genreIds IS NULL OR tb_movie_genre.genre_id IN (:genreIds))
	AND (LOWER(tb_movie.name) LIKE LOWER(CONCAT('%',:name,'%')))
	) AS tb_result
	""")
    List<MovieCardDTO> searchMovies(List<Long> genreIds);

}
