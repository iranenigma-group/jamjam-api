package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.MediaType;
import ir.jjiitv.jamjam.repositories.MediaTypeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MediaTypeService {

    private final MediaTypeRepository mediaTypeRepository;

    public MediaTypeService(MediaTypeRepository mediaTypeRepository) {
        this.mediaTypeRepository = mediaTypeRepository;
    }

    // Returns all media types (basic info)
    public List<MediaType> getAllMediaTypes() {
        return mediaTypeRepository.findAll();
    }

    // Returns media types with associated videos
    // (Assumes MediaType entity maps its videos collection appropriately)
    public List<MediaType> getMediaTypesWithVideos() {
        return mediaTypeRepository.findAll();
    }

    public Optional<MediaType> getById(Long id) {
        return mediaTypeRepository.findById(id);
    }

   public Optional<MediaType> getBySlug(String slug) {
        return mediaTypeRepository.findBySlug(slug);
    }


    public Optional<MediaType> getMediaTypeById(Long id) {
        return mediaTypeRepository.findById(id);
    }

    public MediaType createMediaType(MediaType mediaType) {
        return mediaTypeRepository.save(mediaType);
    }

    public MediaType updateMediaType(Long id, MediaType mediaTypeDetails) {
        return mediaTypeRepository.findById(id)
                .map(mediaType -> {
                    mediaType.setTitle(mediaTypeDetails.getTitle());
                    mediaType.setCover(mediaTypeDetails.getCover());
                    mediaType.setHomepage(mediaTypeDetails.getHomepage());
                    mediaType.setSlug(mediaTypeDetails.getSlug());
                    mediaType.setOrdering(mediaTypeDetails.getOrdering());
                    return mediaTypeRepository.save(mediaType);
                }).orElseThrow(() -> new RuntimeException("MediaType not found with id " + id));
    }

    public void deleteMediaType(Long id) {
        mediaTypeRepository.deleteById(id);
    }

    public Page<MediaType> getAllMediaTypesPage(Pageable pageable, String search) {
        if (search == null || search.isEmpty()) {
            return mediaTypeRepository.findAll(pageable);
        } else {
            return mediaTypeRepository.findByTitleContainingIgnoreCase(search, pageable);
        }
    }
}
