package com.backend.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.backend.model.SectionItem;
import java.util.List;

public interface SectionItemRepository extends JpaRepository<SectionItem, Long> {
    List<SectionItem> findBySectionId(Long sectionId);
}
