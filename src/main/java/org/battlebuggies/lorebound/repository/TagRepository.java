package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TagRepository extends JpaRepository<Tag, Integer> {
    List<Tag> findByTitleIgnoreCase(String title);
}
