package com.inventory_management_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String itemName;

    private Boolean stockAvailable;

    @ManyToOne
    @JoinColumn(name="item_type_id")
    private ItemType itemType;

    @ManyToOne
    @JoinColumn(name="purchase_id")
    private Purchase purchase;
}
