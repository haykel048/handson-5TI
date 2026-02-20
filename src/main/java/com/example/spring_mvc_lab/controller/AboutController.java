package com.example.spring_mvc_lab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("textHello", "Hello haykel from about page");
        model.addAttribute("tempatTanggalLahir", "Sumbul, 3 Januari 2006");
        model.addAttribute("alamat", "Sumbul, Indonesia");
        model.addAttribute("email", "2481048@unai.edu");
        model.addAttribute("noTelepon", "085762140765");
        model.addAttribute("pendidikan", "SMA");
        model.addAttribute("Hobi", "Badmin");
        return "about";
    }
}