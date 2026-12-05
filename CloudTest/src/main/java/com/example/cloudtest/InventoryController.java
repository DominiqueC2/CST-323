
package com.example.cloudtest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/items")
public class InventoryController {

    private final InventoryRepo repository;

    public InventoryController(InventoryRepo repository) {
        this.repository = repository;
    }
    
    @GetMapping("/")
    public String home() {
        return "redirect:/items";
    }

    @GetMapping
    public String inventory(Model model) {
        model.addAttribute("items", repository.findAll());
        return "inventory";
    }

    @GetMapping("/new")
    public String addItem(Model model) {
        model.addAttribute("item", new InventoryItem());
        model.addAttribute("pageTitle", "Add Item");
        return "item";
    }

    @PostMapping("/save")
    public String saveItem(@ModelAttribute InventoryItem item) {
        repository.save(item);
        return "redirect:/items";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("item",
                repository.findById(id).orElseThrow());
        return "details";
    }

    @GetMapping("/{id}/edit")
    public String editItem(@PathVariable Long id, Model model) {
        model.addAttribute("item",
                repository.findById(id).orElseThrow());
        model.addAttribute("pageTitle", "Edit Item");
        return "item";
    }

    @PostMapping("/{id}/delete")
    public String deleteItem(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/items";
    }
}

