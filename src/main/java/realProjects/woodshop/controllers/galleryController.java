package realProjects.woodshop.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import realProjects.woodshop.Repositories.GalleryRepository;
import realProjects.woodshop.Repositories.GalleryTypeRepository;
import realProjects.woodshop.entities.Gallery;
import realProjects.woodshop.entities.Gallery_Type;

import java.util.List;


@Controller
public class galleryController {

    @Autowired
    private GalleryRepository galleryRepository;

    @Autowired
    private GalleryTypeRepository galleryTypeRepository;


    @GetMapping("/galleryType/{id}")
    public String galleryType(@PathVariable("id") int typeid, Model model){
        System.out.println(typeid);
        List<Gallery> galleries=galleryRepository.findAllByType_Id(typeid);
        model.addAttribute("galaries",galleries);
        return "Gallery_Details";

    }
    @GetMapping("/items")
    @ResponseBody
    public List<Gallery_Type> getGallery(){
        List<Gallery_Type> items=galleryTypeRepository.findAll();
        return items;
    }
}
