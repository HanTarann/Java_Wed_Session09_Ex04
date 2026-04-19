package org.example.bai4.controller;

import org.example.bai4.model.ShopRegistration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("regInfo") // Lưu đối tượng regInfo vào Session Server
public class RegisterController {

    /*
     * PHẦN 1 - PHÂN TÍCH GIẢI PHÁP:
     * // GP1: Dùng Hidden Input -> Đẩy data xuống Client. Rủi ro: Khách có thể F12 sửa dữ liệu, bảo mật kém.
     * // GP2: Dùng @SessionAttributes -> Giữ data tại Server. Ưu điểm: Bảo mật cao, Client không thể can thiệp.
     * * PHẦN 2 - SO SÁNH & LỰA CHỌN:
     * // So sánh: GP2 bảo mật tốt hơn GP1 nhưng tốn RAM Server hơn.
     * // Lựa chọn: Dùng GP2 (@SessionAttributes) để xử lý form lớn, kết hợp giải phóng bộ nhớ để tránh tràn RAM.
     */

    @ModelAttribute("regInfo")
    public ShopRegistration setUpForm() {
        return new ShopRegistration(); // Khởi tạo nếu chưa tồn tại
    }

    @GetMapping("/step1")
    public String viewStep1() { return "step1"; }

    @PostMapping("/step1")
    public String postStep1(@ModelAttribute("regInfo") ShopRegistration regInfo) {
        return "redirect:/register/step2";
    }

    @GetMapping("/step2")
    public String viewStep2() { return "step2"; }

    @PostMapping("/step2")
    public String postStep2(@ModelAttribute("regInfo") ShopRegistration regInfo) {
        return "redirect:/register/step3";
    }

    @GetMapping("/step3")
    public String viewStep3() { return "step3"; }

    @PostMapping("/finish")
    public String finishRegistration(@ModelAttribute("regInfo") ShopRegistration regInfo, SessionStatus status) {
        // Log giả lập lưu vào Database thành công
        System.out.println("Lưu Shop: " + regInfo.getShopName());

        // PHẦN 3 - GIẢI QUYẾT BẪY TRÀN RAM:
        status.setComplete(); // Xóa sạch đối tượng regInfo khỏi Session ngay sau khi lưu DB thành công

        return "redirect:/register/success";
    }

    @GetMapping("/success")
    public String success() { return "success"; }
}
