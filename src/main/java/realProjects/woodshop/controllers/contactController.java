package realProjects.woodshop.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import realProjects.woodshop.Repositories.ContactRepository;
import realProjects.woodshop.entities.Contact;

@Controller
public class contactController {
    @InitBinder
    public void initBinder(WebDataBinder dataBinder){

        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);

        dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
    }
    @Autowired
    private ContactRepository contactRepository;

    @GetMapping("/contact")
    public String contact(Model model){
        Contact contact=new Contact();
        model.addAttribute("contactinfo",contact);
        return "contact";

    }
    @PostMapping("/thank")
    public String thank(@Valid  @ModelAttribute("contactinfo")Contact contactinfo, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "contact";
        }
        contactRepository.save(contactinfo);
        return  "redirect:/home";
    }
}
