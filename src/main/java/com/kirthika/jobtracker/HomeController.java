package com.kirthika.jobtracker;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
public class HomeController {

    private final JobRepository repo;

    public HomeController(JobRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(name = "keyword", defaultValue = "") String keyword,
            @RequestParam(name = "filter", defaultValue = "") String filter,
            Model model) {
        model.addAttribute("job", new Job());
        model.addAttribute("jobs",
                repo.findByCompanyContainingIgnoreCaseAndStatusContaining(keyword, filter));
        return "home";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("job") Job job,
                       BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("jobs", repo.findAll());
            return "home";
        }
        repo.save(job);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("job", repo.findById(id).orElseThrow());
        model.addAttribute("jobs", repo.findAll());
        return "home";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }

    @ModelAttribute
    public void addCounts(Model model) {
        model.addAttribute("applied", repo.countByStatus("Applied"));
        model.addAttribute("interview", repo.countByStatus("Interview"));
        model.addAttribute("offer", repo.countByStatus("Offer"));
        model.addAttribute("rejected", repo.countByStatus("Rejected"));
    }
}
