package org.battlebuggies.lorebound.repository;

import org.battlebuggies.lorebound.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Integer> {
}
