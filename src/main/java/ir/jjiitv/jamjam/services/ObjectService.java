package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.*;
import ir.jjiitv.jamjam.entities.*;
import ir.jjiitv.jamjam.entities.Object;
import ir.jjiitv.jamjam.dto.ObjectUpdateDTO;
import ir.jjiitv.jamjam.repositories.*;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

import java.util.List;
import java.util.Optional;

@Service
public class ObjectService {

    private final ObjectRepository ObjectRepository;
    private final MidrollRepository midrollRepository;
    private final CardsRepository cardsRepository;
    private final MovingAdRepository movingAdRepository;
    private final AdRepository adRepository;
    private final PictureAdRepository pictureAdRepository;
    private final VideoRepository videoRepository;
    private final SeasonRepository seasonRepository;
    private final SubtitleRepository subtitleRepository;

    public ObjectService(ObjectRepository ObjectRepository,
                         MidrollRepository midrollRepository,
                         CardsRepository cardsRepository,
                         MovingAdRepository movingAdRepository,
                         AdRepository adRepository,
                         PictureAdRepository pictureAdRepository ,
                         VideoRepository videoRepository, SeasonRepository seasonRepository, SubtitleRepository subtitleRepository) {
        this.ObjectRepository = ObjectRepository;
        this.midrollRepository = midrollRepository;
        this.cardsRepository = cardsRepository;
        this.movingAdRepository = movingAdRepository;
        this.adRepository = adRepository;
        this.pictureAdRepository = pictureAdRepository;
        this.videoRepository = videoRepository;
        this.seasonRepository = seasonRepository;
        this.subtitleRepository = subtitleRepository;
    }

    public ObjectResponseDTO getObjectDetail(Long id) {
        // Retrieve the Object (object)
        Object obj = ObjectRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "این قسمت یافت نشد"));

        if (obj.getBroadcastDate() == null || obj.getBroadcastDate().isAfter(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "زمان پخش فرا نرسیده!");
        }

        // Increment the count field
        int newCount = (obj.getCount() != 0 ? obj.getCount() : 0) + 1;
        obj.setCount(newCount);
        ObjectRepository.save(obj);

        // Use the object's id to query related entities (assuming link field equals object id)
        Optional<Midroll> midrollOpt = midrollRepository.findFirstByObject_Id(obj.getId());
        Optional<Cards> cardsOpt = cardsRepository.findFirstByObject_Id(obj.getId());
        Optional<MovingAd> movingAdOpt = movingAdRepository.findFirstByObject_Id(obj.getId());
        Optional<Ad> adOpt = adRepository.findFirstByObject_Id(obj.getId());
        Optional<PictureAd> pictureOpt = pictureAdRepository.findFirstByObject_Id(obj.getId());

        MidrollResponseDTO midrollDTO = midrollOpt.map(MidrollResponseDTO::fromEntity).orElse(null);
        CardResponseDTO cardsDTO = cardsOpt.map(CardResponseDTO::fromEntity).orElse(null);
        MovingAdResponseDTO movingAdDTO = movingAdOpt.map(MovingAdResponseDTO::fromEntity).orElse(null);
        AdResponseDTO adDTO = adOpt.map(AdResponseDTO::fromEntity).orElse(null);
        PictureAdResponseDTO pictureDTO = pictureOpt.map(PictureAdResponseDTO::fromEntity).orElse(null);

        // Build the response DTO including extra fields
        return ObjectResponseDTO.fromEntity(obj, midrollDTO, cardsDTO, pictureDTO, movingAdDTO, adDTO);
    }

    public Page<Object> getObjects(Pageable pageable, String search , Long videoId) {
        return ObjectRepository.search(search, videoId, pageable);
/*
        if (search == null || search.isEmpty()) {
            return ObjectRepository.findAll(pageable);
        } else {
            // Search in both title and description fields (ignoring case)
            return ObjectRepository.findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(search, search, pageable);
        }*/
    }

    public List<Object> getObjectsByVideo(Video video) {
        return ObjectRepository.findByVideoAndBroadcastDateLessThanEqual(video, LocalDateTime.now());
    }

    public Optional<Object> getObjectById(Long id) {
        return ObjectRepository.findById(id);
    }

    public Object createObject(Object object) {
        return ObjectRepository.save(object);
    }


//    @Transactional
    public Object updateObject(Long id, ObjectUpdateDTO dto) {
        Object existing = ObjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("قسمتی با این آیدی یافت نشد! " + id));

        // Scalars
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setPoster(dto.getPoster());
        existing.setCount(dto.getCount());
        existing.setVideoObject(dto.getVideoObject());


        if (dto.getVideoId() != null) {
            var v = videoRepository.getReferenceById(dto.getVideoId());
            existing.setVideo(v);
        } else {
            existing.setVideo(null);
        }

        if (dto.getSeasonId() != null) {
            var v = seasonRepository.getReferenceById(dto.getSeasonId());
            existing.setSeason(v);
        } else {
            existing.setSeason(null);
        }

        if (dto.getSubtitleIds() != null) {
            var managedSubs = subtitleRepository.findAllById(dto.getSubtitleIds());
            // replace the collection contents
            existing.getSubtitles().clear();
            existing.getSubtitles().addAll(managedSubs);
        }

        ObjectRepository.save(existing);
        return existing;
    }

    public void deleteObject(Long id) {
        ObjectRepository.deleteById(id);
    }

    public Object save(Object obj) {
        return ObjectRepository.save(obj);
    }
}
