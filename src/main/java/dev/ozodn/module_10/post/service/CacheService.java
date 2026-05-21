package dev.ozodn.module_10.post.service;

import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CacheService {

    @Getter
    private final ConcurrentHashMap<Object, Map<String, Object>> cache = new ConcurrentHashMap<>();

    public void put(Map<String, Object> model) {
        cache.putIfAbsent(model.get("id"), model);
    }

    public Map<String, Object> get(Object key) {
        return cache.get(key);
    }
}
