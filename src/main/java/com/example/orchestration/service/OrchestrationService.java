package com.example.orchestration.service;

import io.camunda.client.CamundaClient;
import io.camunda.client.api.response.DeploymentEvent;
import io.camunda.client.api.response.ProcessInstanceEvent;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrchestrationService {
    private final CamundaClient client;

    public OrchestrationService(CamundaClient client) {
        this.client = client;
    }

    public void sendMessage(String processName, String processId, Map<String, Object> map) {
        deployProcess(client, processName);
        startProcess(client, processId, map);
    }

    private void deployProcess(CamundaClient client, String processName) {
        DeploymentEvent deploymentEvent = client.newDeployResourceCommand()
                .addResourceFromClasspath(processName)
                .send()
                .join();

        System.out.println("Deployment successful: " + deploymentEvent.getKey());
    }

    private void startProcess(CamundaClient client, String processId, Map<String, Object> map) {
        ProcessInstanceEvent processInstanceEvent = client.newCreateInstanceCommand()
                .bpmnProcessId(processId)
                .latestVersion()
                .variables(map)
                .send()
                .join();

        System.out.println("Process instance created: " + processInstanceEvent.getProcessInstanceKey());
    }
}
