package com.restaurant.Bai2.controller;

import com.re.ss07bt01.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    // Method-level @ModelAttribute:
    // Chạy trước mỗi handler trong controller và tự động đẩy "categories" vào Model.
    // Vì vậy cả 3 trang add/edit/search đều nhận được danh sách này mà không cần lặp code.
    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    // Trang thêm món: chỉ cần chuẩn bị object dish cho form binding.
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    // Trang sửa món: demo dữ liệu cũ để hiển thị lại lên form.
    // categories đã có sẵn nhờ method @ModelAttribute phía trên.
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    // Trang tìm kiếm: không cần add categories thủ công.
    @GetMapping("/search")
    public String showSearchPage() {
        return "dish-search";
    }
}
