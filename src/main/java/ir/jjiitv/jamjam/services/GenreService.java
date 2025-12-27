package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Genre;
import ir.jjiitv.jamjam.repositories.GenreRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    public List<Genre> findAllByIds(List<Long> ids) {
        return genreRepository.findAllById(ids);
    }

    public Page<Genre> getAllGenres(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return genreRepository.findAll(pageable);
        } else {
            return genreRepository.findByNameContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<Genre> getGenreById(Long id) {
        return genreRepository.findById(id);
    }

    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    public Genre updateGenre(Long id, Genre genreDetails) {
        return genreRepository.findById(id)
                .map(genre -> {
                    genre.setName(genreDetails.getName());
                    genre.setSlug(genreDetails.getSlug());
                    genre.setCover(genreDetails.getCover());
                    genre.setOrder(genreDetails.getOrder());
                    return genreRepository.save(genre);
                }).orElseThrow(() -> new RuntimeException("Genre not found with id " + id));
    }

    public void deleteGenre(Long id) {
        genreRepository.deleteById(id);
    }


}
