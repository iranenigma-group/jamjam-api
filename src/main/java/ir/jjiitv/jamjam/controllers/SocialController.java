package ir.jjiitv.jamjam.controllers;

import ir.jjiitv.jamjam.entities.Social;
import ir.jjiitv.jamjam.services.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/social")
public class SocialController {

    @Autowired
    private SocialService socialService;


    @GetMapping("")
    public List<Social> getAllSocial() {
        return socialService.getAllSocial();
    }
}
