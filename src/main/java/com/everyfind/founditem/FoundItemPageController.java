package com.everyfind.founditem;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FoundItemPageController {

    @GetMapping("/found/items/new")
    public String foundItemPage() {
        return "found-item-form";
    }

    @GetMapping("/found/items/{foundId}/page")
    public String foundItemDetailPage() {
        return "found-detail";
    }
}