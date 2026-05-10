package com.canteen.app.repository;

import com.canteen.app.model.College;
import com.canteen.app.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    // Get all menu items for a college
    List<MenuItem> findByCollege(College college);

    // Filter by college and category
    List<MenuItem> findByCollegeAndCategoryIgnoreCase(College college, String category);

    // Get only available items for a college
    List<MenuItem> findByCollegeAndAvailableTrue(College college);

    // Filter by college, category and availability
    List<MenuItem> findByCollegeAndCategoryIgnoreCaseAndAvailableTrue(
            College college, String category);
}