package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.model.Tag;
import org.battlebuggies.lorebound.repository.TagRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class TagService {

    private final TagRepository tagRepository;

    public TagService(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    public Set<Tag> getOrCreateTags(Collection<String> tagTitles) {

        Set<Tag> tags = new HashSet<>();

        for (String title : tagTitles) {

            String cleanTitle = title.trim();

            if (cleanTitle.isEmpty()) {
                continue;
            }

            Tag tag = tagRepository.findByTitleIgnoreCase(cleanTitle)
                    .stream()
                    .findFirst()
                    .orElseGet(() ->
                            tagRepository.save(
                                    new Tag(cleanTitle)));

            tags.add(tag);
        }

        return tags;
    }
}