package com.redis.FAQApplication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.management.RuntimeErrorException;
@Service
public class FaqService {
    @Autowired
    private FaqRepository faqRepository;


    @Cacheable(value="faqcache",key="#id")
    public FAQ getFaqById(Long id) {
        System.out.println("Fetching faq from db for id: "+id);
        return faqRepository.findById(id).orElseThrow(()->new RuntimeException("FAQ not present"));
    }

    @CachePut(value="faqcache",key="#id")
    public FAQ updateFaq(FAQ faq, Long id) {
        System.out.println("Updating faq from db for id: "+id);
        FAQ existingFaq=faqRepository.findById(id).orElseThrow(()->new RuntimeException("FAQ not present"));
        existingFaq.setQuestion(faq.getQuestion());
        existingFaq.setAnswer(faq.getAnswer());
        existingFaq.setCategory(faq.getCategory());
        return faqRepository.save(existingFaq);
    }


    public FAQ saveFaq(FAQ faq) {
        return faqRepository.save(faq);
    }

    @CacheEvict(value="faqcache",key="#id")
    public void deleteFaqById(Long id) {
        System.out.println("Deleting faq from db for id: "+id);
        faqRepository.deleteById(id);
    }
}
