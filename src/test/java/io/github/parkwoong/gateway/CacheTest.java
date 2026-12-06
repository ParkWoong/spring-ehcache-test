package io.github.parkwoong.gateway;

import static org.junit.jupiter.api.Assertions.*;

import io.github.parkwoong.gateway.cache.CachedItem;
import io.github.parkwoong.gateway.cache.CachedItemRepository;

import lombok.RequiredArgsConstructor;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestConstructor;

import javax.cache.CacheManager;

@SpringBootTest
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
@RequiredArgsConstructor
class CacheTest {
    private final CachedItemRepository repository;
    private final CacheManager manager;

    @Test
    void loadsReadOnlyEntityAndCacheManager() {
        CachedItem row = new CachedItem("sample", "hello");
        repository.saveAndFlush(row);
        assertEquals("hello", repository.findById("sample").get().getValue());
        assertNotNull(manager);
    }
}
