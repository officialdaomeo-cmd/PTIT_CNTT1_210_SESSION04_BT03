package com.restaurant.controller;

import com.restaurant.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller("legacyControllerBai3")
public class LegacyController {

    private final OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/bai3/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/bai3/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable("id") Long id) {

        return "Chi tiet don hang so "+id ;
    }
    // em dùng pathVariable vì đề cho id là 5 thì dùng path nó cho phép lấy ra 1 đối tựơng cụ thể
    // còn request thì dùng nhiều hơn ở tìm kiếm hay lọc


    @GetMapping("/bai3/menu")
    @ResponseBody
    public String getMenu(@RequestParam(name = "category", required = false, defaultValue = "chay") String category) {
        return "Menu loại: " + category;
    }


}