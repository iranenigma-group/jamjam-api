package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.Image;
import ir.jjiitv.jamjam.repositories.ImageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ImageService {

    @Autowired
    private ImageRepository imageRepository;

    public Page<Image> getAllImages(Pageable pageable, String search, Long liveId) {
        if (liveId != null) {
            if (search != null && !search.trim().isEmpty()) {
                return imageRepository.findByLive_IdAndImageContainingIgnoreCase(liveId, search, pageable);
            } else {
                return imageRepository.findByLive_Id(liveId, pageable);
            }
        } else {
            if (search != null && !search.trim().isEmpty()) {
                return imageRepository.findByImageContainingIgnoreCase(search, pageable);
            } else {
                return imageRepository.findAll(pageable);
            }
        }
    }

    public Optional<Image> getImageById(Long id) {
        return imageRepository.findById(id);
    }

    public Image createImage(Image image) {
        return imageRepository.save(image);
    }

    public Image updateImage(Long id, Image imageDetails) {
        return imageRepository.findById(id)
                .map(image -> {
                    image.setImage(imageDetails.getImage());
                    image.setLive(imageDetails.getLive());
                    return imageRepository.save(image);
                })
                .orElseThrow(() -> new RuntimeException("Image not found with id " + id));
    }

    public void deleteImage(Long id) {
        imageRepository.deleteById(id);
    }
}
