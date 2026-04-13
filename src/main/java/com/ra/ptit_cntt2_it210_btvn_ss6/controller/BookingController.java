package com.ra.ptit_cntt2_it210_btvn_ss6.controller;

import com.ra.ptit_cntt2_it210_btvn_ss6.dto.BookingDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/booking")
public class BookingController {

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("bookingDto", new BookingDto());
        return "booking-form";
    }

    @PostMapping("/save")
    public String handleBooking(
            @Valid @ModelAttribute("bookingDto") BookingDto bookingDto,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "booking-form";
        }
        System.out.println("Thành công!");
        return "redirect:/booking/new";
    }
}
