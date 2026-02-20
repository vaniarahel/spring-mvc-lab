package com.example.spring_mvc_lab.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {
    @GetMapping("/about")
    public String about(Model model){
        model.addAttribute("textHello", "Hello vania from about page");
        model.addAttribute("nim", "2481016");
        model.addAttribute("tempatTanggalLahir", "Bandung, 21 Oktober 2006");
        model.addAttribute("alamat", "Bandung, Indonesia");
        model.addAttribute("email", "2481016@unai.edu");
        model.addAttribute("noTelepon", "0811-2160-716");
        model.addAttribute("jurusan", "Teknik Informatika");
        model.addAttribute("hobi", "Menonton dan Membaca");

        return "about";
    }
}
