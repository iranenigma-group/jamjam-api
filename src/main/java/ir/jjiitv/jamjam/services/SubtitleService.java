package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Subtitle;
import ir.jjiitv.jamjam.repositories.SubtitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SubtitleService {
    @Autowired
    private SubtitleRepository subtitleRepository;

    public Page<Subtitle> getAllSubtitles(Pageable pageable, String search) {
        if (search == null || search.trim().isEmpty()) {
            return subtitleRepository.findAll(pageable);
        } else {
            return subtitleRepository.findByLanguageContainingIgnoreCase(search, pageable);
        }
    }

    public Optional<Subtitle> getSubtitleById(Long id) {
        return subtitleRepository.findById(id);
    }

    public Subtitle createSubtitle(Subtitle subtitle) {
        return subtitleRepository.save(subtitle);
    }

    public Subtitle updateSubtitle(Long id, Subtitle subtitleDetails) {
        return subtitleRepository.findById(id)
                .map(subtitle -> {
                    subtitle.setLanguage(subtitleDetails.getLanguage());
                    subtitle.setFile(subtitleDetails.getFile());
                    subtitle.setObject(subtitleDetails.getObject());
                    return subtitleRepository.save(subtitle);
                }).orElseThrow(() -> new RuntimeException("Subtitle not found with id " + id));
    }

    public void deleteSubtitle(Long id) {
        subtitleRepository.deleteById(id);
    }
}