package com.inventory_management_system.service;

import com.inventory_management_system.dto.ItemRequest;
import com.inventory_management_system.entity.Item;
import com.inventory_management_system.entity.ItemType;
import com.inventory_management_system.entity.Purchase;
import com.inventory_management_system.repository.ItemRepository;
import com.inventory_management_system.repository.ItemTypeRepository;
import com.inventory_management_system.repository.PurchaseRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository itemRepository;
    private final ItemTypeRepository typeRepository;
    private final PurchaseRepository purchaseRepository;

    public ItemService(ItemRepository itemRepository, ItemTypeRepository typeRepository, PurchaseRepository purchaseRepository) {
        this.itemRepository = itemRepository;
        this.typeRepository = typeRepository;
        this.purchaseRepository = purchaseRepository;
    }

    public Item save(ItemRequest request) {

        ItemType type =
                typeRepository.findById(request.getItemTypeId())
                        .orElseThrow(() ->
                                new RuntimeException("Item Type Not Found"));

        Purchase purchase = new Purchase();
        purchase.setPurchaseDate(request.getPurchaseDate());

        purchase = purchaseRepository.save(purchase);

        Item item = new Item();

        item.setItemName(request.getItemName());
        item.setStockAvailable(request.getStockAvailable());
        item.setItemType(type);
        item.setPurchase(purchase);

        return itemRepository.save(item);
    }

//    public String save(
//            @Valid @ModelAttribute ItemRequest itemRequest,
//            BindingResult result,
//            Model model) {
//
//        if (result.hasErrors()) {
//
//            model.addAttribute("types",
//                    typeRepository.findAll());
//
//            return "index";
//        }
//
//        return null;
//    }

    public Item update(Long id, ItemRequest request) {

        Item item = itemRepository.findById(id).orElseThrow();
        item.setItemName(request.getItemName());

        return itemRepository.save(item);
    }

    public void delete(Long id) {
         itemRepository.deleteById(id);
    }

    public Model getAllItems(Model model) {

        Model itemTypes = model.addAttribute("itemType",
                typeRepository.findAll());

        return itemTypes;
    }
}