package com.inventory_management_system.repository;

import com.inventory_management_system.entity.ItemType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemTypeRepository
        extends JpaRepository<ItemType, Long> {
}
