package com.alexander.workorder.module.workorder;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, String> {

    List<WorkOrder> findAllByOrderByIdAsc();

    @Query("""
            SELECT w FROM WorkOrder w
            WHERE LOWER(w.id) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(w.pelanggan) LIKE LOWER(CONCAT('%', :keyword, '%'))
               OR LOWER(w.barang) LIKE LOWER(CONCAT('%', :keyword, '%'))
            ORDER BY w.id ASC
            """)
    List<WorkOrder> searchByKeyword(@Param("keyword") String keyword);
}
