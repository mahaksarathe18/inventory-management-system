package com.inventory_management_system.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ItemRequest {

    @NotBlank(message = "Item Name Required")
    private String itemName;

    @NotNull(message = "Item Type Required")
    private Long itemTypeId;

    @NotNull(message = "Purchase Date Required")
    private LocalDate purchaseDate;

    private Boolean stockAvailable;
}
