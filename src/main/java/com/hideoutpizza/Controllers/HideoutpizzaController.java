package com.hideoutpizza.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("hideoutpizza")
public class HideoutpizzaController {
    @GetMapping("/homepage")
    public String getHomePage() {
        return "index";
    }

    @GetMapping("/aboutus")
    public String getAboutUsPage() {
        return "aboutus";
    }

    @GetMapping("/history")
    public String getHistoryPage() {
        return "history";
    }

    @GetMapping("/menu")
    public String getMenuPage() {
        return "menu";
    }

    @GetMapping("/chef")
    public String getChefPage() {
        return "chef";
    }

    @GetMapping("/order")
    public String getOrderPage() {
        return "orders";
    }

    @GetMapping("/contactus")
    public String getContactUsPage() {
        return "contactus";
    }

    @GetMapping("/signin")
    public String getSingInPage() {
        return "signin";
    }

    @GetMapping("/register")
    public String getRegisterPage() {
        return "register";
    }

    @GetMapping("/location")
    public String getLocationsPage() {
        return "location";
    }

    @GetMapping("/cart")
    public String getCartPage() {
        return "cart";
    }
}
