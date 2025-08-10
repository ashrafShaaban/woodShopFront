package realProjects.woodshop.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import realProjects.woodshop.entities.Contact;

@Controller
public class homeController {

    @GetMapping("/")
    public String home(){
        return "index";
    }
    @GetMapping("/home")
    public String homee(){
        return "index";
    }
    @GetMapping("/aboutus")
    public String about(){
        return "aboutus";
    }
    @GetMapping("/gallery")
    public String gallery(){
        return "OurGallery";
    }

}
