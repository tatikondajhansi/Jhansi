package com.healthcare.notification.controller;

import com.healthcare.common.dto.ApiResponse;
import com.healthcare.common.event.NotificationEvent;
import com.healthcare.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/notifications") @RequiredArgsConstructor
public class NotificationController {
    private final NotificationDispatcher dispatcher;

    @PostMapping("/send")
    public ApiResponse<Void> send(@RequestBody NotificationEvent event) {
        dispatcher.dispatch(event);
        return ApiResponse.success("Notification sent", null);
    }
}
