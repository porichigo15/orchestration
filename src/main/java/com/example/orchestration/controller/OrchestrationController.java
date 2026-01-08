package com.example.orchestration.controller;

import com.example.orchestration.service.OrchestrationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("orchestration")
public class OrchestrationController {
    private final OrchestrationService orchestrationService;

    public OrchestrationController(OrchestrationService orchestrationService) {
        this.orchestrationService = orchestrationService;
    }

    @PostMapping("/create-product-workflow")
    public void sendMessage(@RequestBody Map<String, Object> map) {
        orchestrationService.sendMessage("create-product-workflow.bpmn", "Process_0byx5zj", map);
    }
}
