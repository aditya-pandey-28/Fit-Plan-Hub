package com.example.Fit.Plan.Hub.controller;

import com.example.Fit.Plan.Hub.model.*;
import com.example.Fit.Plan.Hub.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class WebController {

    @Autowired private UserRepository userRepo;
    @Autowired private PlanRepository planRepo;
    @Autowired private SubscriptionRepository subRepo;

    @GetMapping("/")
    public String root(HttpSession session) {
        return (session.getAttribute("user") == null) ? "redirect:/login" : "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
        User user = userRepo.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("user", user);
            return "redirect:/dashboard";
        }
        model.addAttribute("error", "Invalid credentials");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/signup")
    public String showSignupForm() {
        return "signup";
    }

    @PostMapping("/signup")
    public String handleSignup(@ModelAttribute User user) {
        userRepo.save(user);
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Plan> plans = planRepo.findAll();
        model.addAttribute("user", user);
        model.addAttribute("plans", plans);

        if ("TRAINER".equals(user.getRole())) {
            model.addAttribute("newPlan", new Plan());
        }
        return "dashboard";
    }

    @PostMapping("/createPlan")
    public String createPlan(@ModelAttribute Plan plan, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null && "TRAINER".equals(user.getRole())) {
            plan.setTrainer(user);
            planRepo.save(plan);
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/plan/{id}")
    public String viewPlan(@PathVariable Long id, HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Plan plan = planRepo.findById(id).orElseThrow();
        boolean isSubscribed = subRepo.existsByUserIdAndPlanId(user.getId(), id);
        // Note: We use .equals() for Long IDs to be safe
        boolean isOwner = plan.getTrainer().getId().equals(user.getId());

        model.addAttribute("plan", plan);
        model.addAttribute("locked", !isSubscribed && !isOwner);

        return "plan-details";
    }

    @PostMapping("/subscribe/{id}")
    public String subscribe(@PathVariable Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            Subscription sub = new Subscription();
            sub.setUserId(user.getId());
            sub.setPlanId(id);
            subRepo.save(sub);
        }
        return "redirect:/plan/" + id;
    }
}