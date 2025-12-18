package com.roomai.db.object;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FurnitureItemRepository extends JpaRepository<FurnitureItem, Long> {

    List<FurnitureItem> findByProjectId(Long projectId);
}