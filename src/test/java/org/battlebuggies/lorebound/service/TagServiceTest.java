package org.battlebuggies.lorebound.service;

import org.battlebuggies.lorebound.model.Tag;
import org.battlebuggies.lorebound.repository.TagRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TagServiceTest {

    @Mock
    private TagRepository tagRepository;

    @InjectMocks
    private TagService tagService;

    @Test
    void getOrCreateTags_shouldReturnExistingTags() {

        Tag magic = new Tag("Magic");

        when(tagRepository.findByTitleIgnoreCase("Magic"))
                .thenReturn(List.of(magic));

        Set<Tag> result =
                tagService.getOrCreateTags(
                        List.of("Magic"));

        assertEquals(1, result.size());
        assertTrue(result.contains(magic));

        verify(tagRepository)
                .findByTitleIgnoreCase("Magic");

        verify(tagRepository, never())
                .save(any());
    }

    @Test
    void getOrCreateTags_shouldCreateTagWhenNotFound() {

        Tag magic = new Tag("Magic");

        when(tagRepository.findByTitleIgnoreCase("Magic"))
                .thenReturn(List.of());

        when(tagRepository.save(any(Tag.class)))
                .thenReturn(magic);

        Set<Tag> result =
                tagService.getOrCreateTags(
                        List.of("Magic"));

        assertEquals(1, result.size());
        assertTrue(result.contains(magic));

        verify(tagRepository)
                .findByTitleIgnoreCase("Magic");

        verify(tagRepository)
                .save(any(Tag.class));
    }

    @Test
    void getOrCreateTags_shouldCreateMultipleTags() {

        Tag magic = new Tag("Magic");
        Tag weapon = new Tag("Weapon");

        when(tagRepository.findByTitleIgnoreCase("Magic"))
                .thenReturn(List.of());

        when(tagRepository.findByTitleIgnoreCase("Weapon"))
                .thenReturn(List.of());

        when(tagRepository.save(any(Tag.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        Set<Tag> result =
                tagService.getOrCreateTags(
                        List.of("Magic", "Weapon"));

        assertEquals(2, result.size());

        verify(tagRepository, times(2))
                .save(any(Tag.class));
    }

    @Test
    void getOrCreateTags_shouldTrimWhitespace() {

        Tag magic = new Tag("Magic");

        when(tagRepository.findByTitleIgnoreCase("Magic"))
                .thenReturn(List.of(magic));

        Set<Tag> result =
                tagService.getOrCreateTags(
                        List.of("   Magic   "));

        assertEquals(1, result.size());

        verify(tagRepository)
                .findByTitleIgnoreCase("Magic");
    }

    @Test
    void getOrCreateTags_shouldIgnoreEmptyStrings() {

        Set<Tag> result =
                tagService.getOrCreateTags(
                        List.of("", "   ")
                );

        assertTrue(result.isEmpty());

        verifyNoInteractions(tagRepository);
    }

    @Test
    void getOrCreateTags_shouldNotCreateDuplicateTags() {

        Tag magic = new Tag("Magic");

        when(tagRepository.findByTitleIgnoreCase("Magic"))
                .thenReturn(List.of(magic));

        Set<Tag> result =
                tagService.getOrCreateTags(
                        List.of(
                                "Magic",
                                "Magic",
                                "Magic"
                        ));

        assertEquals(1, result.size());
    }
}