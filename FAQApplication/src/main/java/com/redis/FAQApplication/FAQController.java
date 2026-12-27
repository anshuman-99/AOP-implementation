package com.redis.FAQApplication;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/faqs")
public class FAQController {

    private final FaqService faqService;

    public FAQController(FaqService faqService) {
        this.faqService = faqService;
    }

    @GetMapping("/{id}")
    public FAQ getFaqById(@PathVariable Long id){
        return faqService.getFaqById(id);
    }
    @PostMapping
    public FAQ addFaq(@RequestBody FAQ faq){
        return faqService.saveFaq(faq);
    }
    @PutMapping("/{id}")
    public FAQ updateFaqById(@RequestBody FAQ faq,@PathVariable Long id){
        return faqService.updateFaq(faq,id);
    }

    @DeleteMapping("/{id}")
    public void deleteFaqById(@PathVariable Long id){
         faqService.deleteFaqById(id);
    }
}
