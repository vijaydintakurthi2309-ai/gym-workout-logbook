
package com.example.studentcrud.controller;

import com.example.studentcrud.model.Workout;
import com.example.studentcrud.repository.WorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WorkoutController {

    @Autowired
    private WorkoutRepository repository;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("workoutCount", repository.count());
        model.addAttribute("workouts", repository.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String addWorkout(
            @ModelAttribute Workout workout,
            RedirectAttributes redirectAttributes) {

        repository.save(workout);
        redirectAttributes.addFlashAttribute(
                "message", "Workout Added Successfully!");

        return "redirect:/";
    }

    @PostMapping("/delete")
    public String deleteWorkout(
            @RequestParam Long id,
            RedirectAttributes redirectAttributes) {

        repository.deleteById(id);
        redirectAttributes.addFlashAttribute(
                "message", "Workout Deleted Successfully!");

        return "redirect:/";
    }

    @GetMapping("/display")
    public String displayAll(Model model) {
        model.addAttribute("workouts", repository.findAll());
        return "display";
    }

    @GetMapping("/display/{id}")
    public String displayById(@PathVariable Long id, Model model) {
        model.addAttribute(
                "workout", repository.findById(id).orElse(null));
        return "displayOne";
    }

    @GetMapping("/edit/{id}")
    public String editWorkout(@PathVariable Long id, Model model) {
        Workout workout = repository.findById(id).orElse(null);
        model.addAttribute("workout", workout);
        return "edit";
    }

    @PostMapping("/update")
    public String updateWorkout(@ModelAttribute Workout workout,
                                RedirectAttributes redirectAttributes) {
        repository.save(workout);
        redirectAttributes.addFlashAttribute(
                "message", "Workout Updated Successfully!");
        return "redirect:/";
    }
}