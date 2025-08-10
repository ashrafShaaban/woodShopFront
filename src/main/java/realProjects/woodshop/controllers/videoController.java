package realProjects.woodshop.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import realProjects.woodshop.Repositories.VideoRepository;
import realProjects.woodshop.entities.Videos;

import java.util.List;

@Controller
public class videoController {
   @Autowired
   private VideoRepository videoRepository;

   @GetMapping("/showVideos")
    public String showVideos(Model model){
       List<Videos> videos=videoRepository.findAll();
       model.addAttribute("videos",videos);
       return "OurVideos";
   }

}
