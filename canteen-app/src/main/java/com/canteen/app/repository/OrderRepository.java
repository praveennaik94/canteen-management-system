package com.canteen.app.repository;

import com.canteen.app.model.College;
import com.canteen.app.model.Order;
import com.canteen.app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Student order history
    List<Order> findByStudent(User student);

    // Orders by college
    List<Order> findByCollege(College college);

    // Orders by college with items in one query — fixes N+1
    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.items WHERE o.college = :college")
    List<Order> findByCollegeWithItems(@Param("college") College college);

    // Sales report — date range per college
    List<Order> findByCollegeAndCreatedAtBetween(
            College college,
            LocalDateTime start,
            LocalDateTime end
    );

    // Student orders by status
    List<Order> findByStudentAndStatus(User student, String status);
}