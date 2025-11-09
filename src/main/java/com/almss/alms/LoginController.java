//package com.almss.alms;
//import com.almss.alms.AlmsService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//public class LoginController {
//
//    @Autowired
//    private AlmsService almsService;
//
//    @GetMapping("/lg")
//    public String showLoginPage() {
//        return "Iog"; // your HTML page name (login.html)
//    }
//
//    @PostMapping("/lg")
//    public String login(@RequestParam String email,
//                        @RequestParam String password,
//                        Model model) {
//
//        if (almsService.validateLogin(email, password)) {
//            model.addAttribute("message", "Login Successful!");
//            return "redirect:/home"; // redirect to home after successful login
//        } else {
//            model.addAttribute("error", "Invalid email or password!");
//            return "Iog"; // reload same page with error
//        }
//
package com.almss.alms;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoginController {

    @Autowired
    private AlmsService almsService;

    // ✅ Display login page
    @GetMapping("/lg")
    public String showLoginPage() {
        return "Iog"; // Must match your Iog.html file name
    }

    // ✅ Handle login form submission
    @PostMapping("/lg")
    public String processLogin(@RequestParam("email") String email,
                               @RequestParam("password") String password,
                               RedirectAttributes redirectAttributes,
                               Model model) {

        if (almsService.validateLogin(email, password)) {
            // Success message (works even after redirect)
            redirectAttributes.addFlashAttribute("message", "Login Successful!");
            return "redirect:/home"; // Redirect to home page after login
        } else {
            // Error message (displayed on same page)
            model.addAttribute("error", "Invalid email or password!");
            return "Iog"; // Reload login page
        }
    }
}

