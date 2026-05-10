package com.canteen.app.controller;

import com.canteen.app.dto.MenuItemRequest;
import com.canteen.app.dto.MenuItemResponse;
import com.canteen.app.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    // ✅ GET /api/menu/{collegeId}
    @GetMapping("/{collegeId}")
    public ResponseEntity<List<MenuItemResponse>> getMenuByCollege(
            @PathVariable Long collegeId) {
        return ResponseEntity.ok(menuService.getMenuByCollege(collegeId));
    }

    // ✅ GET /api/menu/{collegeId}/category/{category}
    @GetMapping("/{collegeId}/category/{category}")
    public ResponseEntity<List<MenuItemResponse>> getMenuByCategory(
            @PathVariable Long collegeId,
            @PathVariable String category) {
        return ResponseEntity.ok(
                menuService.getMenuByCollegeAndCategory(collegeId, category));
    }

    // ✅ POST /api/menu/{collegeId}
    @PostMapping("/{collegeId}")
    public ResponseEntity<MenuItemResponse> createMenuItem(
            @PathVariable Long collegeId,
            @RequestBody MenuItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(menuService.createMenuItem(collegeId, request));
    }

    // ✅ PUT /api/menu/{itemId}
    @PutMapping("/{itemId}")
    public ResponseEntity<MenuItemResponse> updateMenuItem(
            @PathVariable Long itemId,
            @RequestBody MenuItemRequest request) {
        return ResponseEntity.ok(menuService.updateMenuItem(itemId, request));
    }

    // ✅ DELETE /api/menu/{itemId}
    @DeleteMapping("/{itemId}")
    public ResponseEntity<String> deleteMenuItem(@PathVariable Long itemId) {
        menuService.deleteMenuItem(itemId);
        return ResponseEntity.ok("Menu item deleted successfully");
    }
}