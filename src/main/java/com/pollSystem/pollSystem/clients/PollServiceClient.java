package com.pollSystem.pollSystem.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "pollService",
        url = "${poll.service.url}"
)
public interface PollServiceClient {

    @DeleteMapping("/internal/users/{userId}/answers")
    void deleteUserAnswers(@PathVariable Long userId);
}
