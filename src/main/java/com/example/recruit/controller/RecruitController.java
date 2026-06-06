package com.example.recruit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.recruit.form.ApplicationForm;
import com.example.recruit.service.MailService;
import com.example.recruit.service.NewsService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class RecruitController {

    private final MailService mailService;
    private final NewsService newsService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/company")
    public String company() {
        return "company";
    }

    @GetMapping("/works")
    public String works() {
        return "works";
    }

    @GetMapping("/staff")
    public String staff() {
        return "staff";
    }

    @GetMapping("/news")
    public String news(@RequestParam(defaultValue = "0") int page,
                       Model model) {

        int size = 3;

        model.addAttribute("newsList", newsService.findPage(page, size));
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", newsService.totalPages(size));

        return "news";
    }
    
    @GetMapping("/requirements")
    public String requirements() {
        return "requirements";
    }

    @GetMapping("/contact")
    public String contact(Model model, HttpSession session) {

        ApplicationForm applicationForm =
                (ApplicationForm) session.getAttribute("applicationForm");

        if (applicationForm == null) {
            applicationForm = new ApplicationForm();
        }

        model.addAttribute("applicationForm", applicationForm);

        return "contact";
    }

    @PostMapping("/contact/confirm")
    public String confirm(
            @Valid @ModelAttribute ApplicationForm applicationForm,
            BindingResult bindingResult,
            Model model,
            HttpSession session) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("applicationForm", applicationForm);
            return "contact";
        }

        session.setAttribute("applicationForm", applicationForm);
        model.addAttribute("applicationForm", applicationForm);

        return "confirm";
    }

    @PostMapping("/contact/send")
    public String send(HttpSession session) {

        ApplicationForm applicationForm =
                (ApplicationForm) session.getAttribute("applicationForm");

        if (applicationForm == null) {
            return "redirect:/contact";
        }

        mailService.sendApplicationMail(applicationForm);
        session.removeAttribute("applicationForm");

        return "redirect:/thanks";
    }

    @GetMapping("/thanks")
    public String thanks() {
        return "thanks";
    }
}