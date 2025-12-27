package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.entities.LiveIndex;
import ir.jjiitv.jamjam.repositories.LiveIndexRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import ir.jjiitv.jamjam.dto.LiveIndexAdminDTO;

@Service
public class LiveIndexService {

    private final LiveIndexRepository liveIndexRepository;

    public LiveIndexService(LiveIndexRepository liveIndexRepository) {
        this.liveIndexRepository = liveIndexRepository;
    }

    public List<LiveIndex> getAllLiveIndices() {
        return liveIndexRepository.findAll();
    }


//    public Page<LiveIndexAdminDTO> getAllLiveIndexes(Pageable pageable, String search) {
//        if (search == null || search.trim().isEmpty()) {
//            return liveIndexRepository.findAll(pageable);
//        } else {
//            return liveIndexRepository.findByTitleContainingIgnoreCase(search, pageable);
//        }
//    }

    public Page<LiveIndexAdminDTO> getAllLiveIndexes(Pageable pageable, String search) {
        Page<LiveIndex> page = (search == null || search.isBlank())
                ? liveIndexRepository.findAll(pageable)
                : liveIndexRepository.findByTitleContainingIgnoreCase(search, pageable);

        return page.map(LiveIndexAdminDTO::fromEntity);
    }

    public Optional<LiveIndex> getLiveIndexById(Long id) {
        return liveIndexRepository.findById(id);
    }

    public Optional<LiveIndexAdminDTO> getLiveIndexDtoById(Long id) {
        return liveIndexRepository.findById(id)                     // loads notLive via @EntityGraph
                .map(LiveIndexAdminDTO::fromEntity);
    }

    public LiveIndex createLiveIndex(LiveIndex liveIndex) {
        return liveIndexRepository.save(liveIndex);
    }

    public LiveIndex updateLiveIndex(Long id, LiveIndex liveIndexDetails) {
        return liveIndexRepository.findById(id)
                .map(liveIndex -> {
                    liveIndex.setTitle(liveIndexDetails.getTitle());
                    liveIndex.setPoster(liveIndexDetails.getPoster());
                    liveIndex.setPosterMobile(liveIndexDetails.getPosterMobile());
                    liveIndex.setTimer(liveIndexDetails.getTimer());
                    liveIndex.setRepeatable(liveIndexDetails.isRepeatable());
                    liveIndex.setLink(liveIndexDetails.getLink());
                    liveIndex.setLiveTime(liveIndexDetails.getLiveTime());
                    liveIndex.setDaysOfWeek(liveIndexDetails.getDaysOfWeek());
                    liveIndex.setNotLive(liveIndexDetails.getNotLive());
                    return liveIndexRepository.save(liveIndex);
                }).orElseThrow(() -> new RuntimeException("LiveIndex not found with id " + id));
    }

    public void deleteLiveIndex(Long id) {
        liveIndexRepository.deleteById(id);
    }

}
