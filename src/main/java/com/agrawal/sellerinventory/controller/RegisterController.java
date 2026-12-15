package com.agrawal.sellerinventory.controller;

import com.agrawal.sellerinventory.dto.RegisterForm;
import com.agrawal.sellerinventory.entity.User;
import com.agrawal.sellerinventory.repositary.UserRepositary;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegisterController {
    private final UserRepositary userRepositary;
    private final PasswordEncoder passwordEncoder;

    public RegisterController(UserRepositary userRepositary, PasswordEncoder passwordEncoder) {
        this.userRepositary = userRepositary;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("form", new RegisterForm());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form")RegisterForm form,
                           BindingResult result,
                           Model model, RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            return "register";
        }

        if (userRepositary.existsByUsername(form.getUsername())) {
            result.rejectValue("username","exists","Username is already taken");
            return "register";
        }

        if (userRepositary.existsByEmail(form.getEmail())) {
            result.rejectValue("email","exists","Email is already taken");
            return "register";
        }

        User user = new User();
        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setRole(form.getRole());
        userRepositary.save(user);

        model.addAttribute("form", new RegisterForm());
        redirectAttributes.addFlashAttribute("message", "Registration Successful");
        return "redirect:/login";
    }
}
