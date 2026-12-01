package io.github.parkwoong.gateway;

import static org.junit.jupiter.api.Assertions.*;

import io.github.parkwoong.gateway.cache.CachedItem;
import io.github.parkwoong.gateway.cache.CachedItemRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.cache.CacheManager;

@SpringBootTest
class CacheTest {
    @Autowired CachedItemRepository repository;
    @Autowired CacheManager manager;

    @Test
    void loadsReadOnlyEntityAndCacheManager() {
        CachedItem row = new CachedItem("sample", "hello");
        repository.saveAndFlush(row);
        assertEquals("hello", repository.findById("sample").get().getValue());
        assertNotNull(manager);
    }
}
