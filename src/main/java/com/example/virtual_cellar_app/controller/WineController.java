package com.example.virtual_cellar_app.controller;

import com.example.virtual_cellar_app.domain.Wine;
import com.example.virtual_cellar_app.domain.WineType;
import com.example.virtual_cellar_app.repository.WineRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/wines")
public class WineController {

    private final WineRepository wineRepository;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("wines", wineRepository.findAll());
        return "wines/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        var wine = wineRepository.findById(id).orElseThrow();
        model.addAttribute("wine", wine);
        return "wines/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("wine", new Wine());
        model.addAttribute("types", WineType.values());
        return "wines/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("wine") Wine wine,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("types", WineType.values());
            return "wines/form";
        }
        wineRepository.save(wine);
        return "redirect:/wines";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var wine = wineRepository.findById(id).orElseThrow();
        model.addAttribute("wine", wine);
        model.addAttribute("types", WineType.values());
        return "wines/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("wine") Wine wine,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("types", WineType.values());
            return "wines/form";
        }
        wine.setId(id);
        wineRepository.save(wine);
        return "redirect:/wines";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        wineRepository.deleteById(id);
        return "redirect:/wines";
    }
}