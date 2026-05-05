package com.ecommerce.exercise_02.controller;

import com.ecommerce.exercise_02.dto.EmployeeDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {
    /*
    * code đã có kiểm tra bindingResult.hasErrors() và return "employee-form" nhưng hệ thống vẫn quăng lỗi 400 Bad Request
    * là vì: Spring không dùng BindingResult của bạn, mà ném exception luôn khi validate fail
    * Nguyên nhân 1: Sai vị trí BindingResult
    * Spring sẽ:
    * -> Không bind lỗi vào bindingResult
    * -> Ném exception luôn → 400
    * Nguyên nhân 2 (cũng rất hay gặp): Bạn đang dùng REST-style validation
    * thì Spring sẽ dùng:
    * MethodArgumentNotValidException
    * không đi qua BindingResult
    * auto trả về 400
    * HR thấy “trang trắng”?
    * Vì:
    * Exception không được handle
    * Spring trả về 400 mặc định
    * Không có view → trắng bóc
    */
    @GetMapping("/hr/add-employee")
    public String showForm(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "employee-form";
    }

    @PostMapping("/hr/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDto employeeDto,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            return "employee-form";
        }

        return "redirect:/hr/success";
    }

    @GetMapping("/hr/success")
    public String successPage() {
        return "/hr/success";
    }
}
