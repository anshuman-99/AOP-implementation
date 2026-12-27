package com.redis.FAQApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class CacheController {

    @Autowired
    private CacheManager cacheManager;

    @GetMapping("/cache")
    public Map<String,Object> getCacheDetails(){
        Map<String,Object> result=new HashMap<>();
        for(String name: cacheManager.getCacheNames()){
            Cache cache=cacheManager.getCache(name);
            result.put(name,cache.getNativeCache());
        }
        return result;
    }
}
