package io.github.parkwoong.gateway.cache;

import org.springframework.data.jpa.repository.JpaRepository;
public interface CachedItemRepository extends JpaRepository<CachedItem, String> {}
