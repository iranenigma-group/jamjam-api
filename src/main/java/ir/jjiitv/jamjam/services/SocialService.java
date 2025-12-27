package ir.jjiitv.jamjam.services;

import ir.jjiitv.jamjam.dto.SocialCreateDTO;
import ir.jjiitv.jamjam.entities.Social;
import ir.jjiitv.jamjam.repositories.SocialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SocialService {
    @Autowired
    private  SocialRepository socialRepository;


    public List<Social> getAllSocial() {
        return socialRepository.findAll();
    }

    public Social createSocial(SocialCreateDTO dto) {
        Social social = new Social();
        social.setName(dto.getName());
        social.setLink(dto.getLink());
        social.setPicture(dto.getPicture());
        return socialRepository.save(social);
    }

    public Social getSocialById(Long id) {
        return socialRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Social entity not found"));
    }

    public Page<Social> getAllSocials(Pageable pageable, String search) {
        if (search == null || search.isEmpty()) {
            return socialRepository.findAll(pageable);
        } else {
            return socialRepository.findByNameContainingIgnoreCaseOrLinkContainingIgnoreCase(search, search, pageable);
        }
    }

    public Social updateSocial(Long id, SocialCreateDTO dto) {
        Social social = socialRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Social entity not found"));
        social.setName(dto.getName());
        social.setLink(dto.getLink());
        social.setPicture(dto.getPicture());
        return socialRepository.save(social);
    }

    public void deleteSocial(Long id) {
        if (!socialRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Social entity not found");
        }
        socialRepository.deleteById(id);
    }
}
