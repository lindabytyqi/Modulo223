package ch.samt.esercizio1.controller;

import ch.samt.esercizio1.domain.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class HelloController {
    private final Map<Long, User> users = new HashMap<>();
    @GetMapping("/")
    public String index() {
        return "index";
    }
    @GetMapping("/index/{name}")
    public String userName(Model model, @PathVariable("name") String userName) {
            model.addAttribute("name");
        return "index";
    }
    @GetMapping("/addUser")
    public String addUser(Model model) {
        model.addAttribute("user", new User());
        return "addUser";
    }
    @PostMapping("/addUser")
    public String saveUsers(@ModelAttribute User user, Model model) {
        users.put(user);
        model.addAttribute("users", users);
        return "userList";
    }

    @GetMapping("/load")
    public String loadUser(@RequestParam Long userId, Model model) {
        User user = users.get(userId);

        if (user == null) {
            model.addAttribute("error", "User not found");
        } else {
            model.addAttribute("user", user);
        }

        return "user-load";
    }



}
