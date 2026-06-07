package com.inventory_management_system.controller;

import com.inventory_management_system.dto.ItemRequest;
import com.inventory_management_system.entity.Item;
import com.inventory_management_system.repository.ItemTypeRepository;
import com.inventory_management_system.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService itemService;
    public ItemController( ItemService itemService) {
        this.itemService = itemService;
    }

//    @PostMapping
//    public ResponseEntity<?> saveItem(@Valid @RequestBody ItemRequest request) {
//
//        return ResponseEntity.ok(itemService.save(request));
//    }


//@PostMapping("/save")
//public String saveItem(
//        @Valid @ModelAttribute ItemRequest itemRequest,
//        BindingResult result,
//        Model model) {
//
//     itemService.save(itemRequest, result, model);
//
//    return "redirect:/";
//}

    @PostMapping("/save")
    public String saveItem(
            @Valid @ModelAttribute ItemRequest itemRequest) {
        itemService.save(itemRequest);

        return "redirect:/";
    }


    @PutMapping("/{id}")
    public Item update(@PathVariable Long id, @RequestBody ItemRequest request) {

        return itemService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        itemService.delete(id);
    }
    @GetMapping("/")
    public String showPage(Model model) {

        model.addAttribute("itemRequest", new ItemRequest());
        model.addAttribute("items",
                itemService.getAllItems(model));

        return "index";
    }
}
