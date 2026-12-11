package com.telemetry_api.controller;

import com.telemetry_api.dto.TelemetryPayload;
import com.telemetry_api.entity.Telemetry;
import com.telemetry_api.repository.TelemetryRepository;
import com.telemetry_api.service.TelemetryService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/telemetry")
@RequiredArgsConstructor
public class TelemetryController {
    private static final Logger log = LoggerFactory.getLogger(TelemetryController.class);
    private final TelemetryService telemetryService;

    @PostMapping
    public ResponseEntity<Void> receiveTelemetry(@RequestBody TelemetryPayload payload) {
        log.info("Recebidos dados de telemetria do agente para o hostname.");
        telemetryService.processTelemetry(payload);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<Telemetry>> findAllTelemetry() {
        log.info("Recebida solicitação para buscar registros de telemetria.");
        List<Telemetry> telemetryList = telemetryService.getLatestTelemetry();
        return ResponseEntity.ok(telemetryList);
    }
}
