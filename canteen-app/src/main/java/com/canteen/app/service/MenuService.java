package com.canteen.app.service;

import com.canteen.app.dto.MenuItemRequest;
import com.canteen.app.dto.MenuItemResponse;
import com.canteen.app.model.College;
import com.canteen.app.model.MenuItem;
import com.canteen.app.repository.CollegeRepository;
import com.canteen.app.repository.MenuItemRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class MenuService {

    private final MenuItemRepository menuItemRepository;
    private final CollegeRepository collegeRepository;

    // ✅ Get all menu items for a college
    public List<MenuItemResponse> getMenuByCollege(Long collegeId) {
        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found"));
        return menuItemRepository.findByCollege(college)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ Get menu items by college and category
    public List<MenuItemResponse> getMenuByCollegeAndCategory(
            Long collegeId, String category) {
        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found"));
        return menuItemRepository
                .findByCollegeAndCategoryIgnoreCaseAndAvailableTrue(college, category)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ Create menu item
    public MenuItemResponse createMenuItem(Long collegeId, MenuItemRequest request) {

        if (request.getName() == null || request.getName().isBlank()) {
            throw new RuntimeException("Name is required");
        }
        if (request.getPrice() == null || request.getPrice() <= 0) {
            throw new RuntimeException("Price must be greater than 0");
        }
        if (request.getCategory() == null || request.getCategory().isBlank()) {
            throw new RuntimeException("Category is required");
        }
        if (request.getAvailableQuantity() == null || request.getAvailableQuantity() <= 0) {
            throw new RuntimeException("Available quantity must be greater than 0");
        }

        College college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found"));

        MenuItem menuItem = MenuItem.builder()
                .name(request.getName())
                .price(request.getPrice())
                .category(request.getCategory())
                .availableQuantity(request.getAvailableQuantity())
                .available(request.getAvailable() != null ? request.getAvailable() : true)
                .college(college)
                .build();

        return mapToResponse(menuItemRepository.save(menuItem));
    }

    // ✅ Update menu item
    public MenuItemResponse updateMenuItem(Long itemId, MenuItemRequest request) {
        MenuItem existing = menuItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));

        if (request.getName() != null && !request.getName().isBlank()) {
            existing.setName(request.getName());
        }
        if (request.getPrice() != null && request.getPrice() > 0) {
            existing.setPrice(request.getPrice());
        }
        if (request.getCategory() != null && !request.getCategory().isBlank()) {
            existing.setCategory(request.getCategory());
        }
        if (request.getAvailableQuantity() != null && request.getAvailableQuantity() >= 0) {
            existing.setAvailableQuantity(request.getAvailableQuantity());
        }
        if (request.getAvailable() != null) {
            existing.setAvailable(request.getAvailable());
        }

        return mapToResponse(menuItemRepository.save(existing));
    }

    // ✅ Delete menu item
    public void deleteMenuItem(Long itemId) {
        if (!menuItemRepository.existsById(itemId)) {
            throw new RuntimeException("Menu item not found");
        }
        menuItemRepository.deleteById(itemId);
    }

    // ✅ Map entity to response
    private MenuItemResponse mapToResponse(MenuItem item) {
        return MenuItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .price(item.getPrice())
                .category(item.getCategory())
                .availableQuantity(item.getAvailableQuantity())
                .available(item.getAvailable())
                .collegeId(item.getCollege().getId())
                .collegeName(item.getCollege().getName())
                .build();
    }
}