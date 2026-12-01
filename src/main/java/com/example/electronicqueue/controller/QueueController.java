
package com.example.electronicqueue.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.electronicqueue.service.QueueService;

@Controller
public class QueueController {

    // Field Injection
    @Autowired
    private QueueService queueService;

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("queues", queueService.getAllQueues());

        return "index";
    }

    @PostMapping("/queues/create")
    public String createQueue(
            @RequestParam String name,
            @RequestParam String ownerName,
            RedirectAttributes redirect) {

        try {
            queueService.createQueue(name, ownerName);
            redirect.addFlashAttribute("success", "Чергу успішно створено!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/";
    }

    @PostMapping("/queues/{id}/join")
    public String joinQueue(
            @PathVariable Long id,
            @RequestParam String username,
            RedirectAttributes redirect) {

        try {
            queueService.joinQueue(id, username);
            redirect.addFlashAttribute("success", "Ви успішно записалися!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/";
    }

    @PostMapping("/queues/{id}/next")
    public String callNext(
            @PathVariable Long id,
            @RequestParam String ownerName,
            RedirectAttributes redirect) {

        try {
            queueService.callNext(id, ownerName);
            redirect.addFlashAttribute("success", "Наступного користувача викликано!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/";
    }

    @PostMapping("/queues/{id}/remove")
    public String removeUser(
            @PathVariable Long id,
            @RequestParam String ownerName,
            @RequestParam String username,
            RedirectAttributes redirect) {

        try {
            queueService.removeUser(id, ownerName, username);
            redirect.addFlashAttribute("success", "Користувача видалено!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/";
    }

    @PostMapping("/queues/{id}/close")
    public String closeQueue(
            @PathVariable Long id,
            @RequestParam String ownerName,
            RedirectAttributes redirect) {

        try {
            queueService.closeQueue(id, ownerName);
            redirect.addFlashAttribute("success", "Чергу закрито!");
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/";
    }

    @GetMapping("/position")
    public String getPosition(
            @RequestParam Long queueId,
            @RequestParam String username,
            RedirectAttributes redirect) {

        try {
            int position = queueService.getPosition(queueId, username);

            if (position == -1) {
                redirect.addFlashAttribute(
                        "error", "Вас немає у цій черзі!"
                );
            } else {
                redirect.addFlashAttribute(
                        "success", "Ваше місце у черзі: " + position
                );
            }

        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/";
    }
}
