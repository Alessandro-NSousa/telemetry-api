package com.telemetry_api.service;

import com.telemetry_api.dto.TelemetryPayload;
import com.telemetry_api.entity.Telemetry;
import com.telemetry_api.repository.TelemetryRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TelemetryService {
    private static final Logger log = LoggerFactory.getLogger(TelemetryService.class);
    private final TelemetryRepository telemetryRepository;

    @Transactional
    public void processTelemetry(TelemetryPayload payload) {
        log.debug("Processing incoming telemetry payload for hostname");

        Telemetry telemetry = Telemetry.builder()
                .hostname(payload.hostname())
                .cpuUsagePercentage(payload.cpuUsagePercentage())
                .memoryTotalMb(payload.memoryTotalMb())
                .memoryUsedMb(payload.memoryUsedMb())
                .diskTotalGb(payload.diskTotalGb())
                .diskUsedGb(payload.diskUsedGb())
                .systemUptimeSeconds(payload.systemUptimeSeconds())
                .build();

        telemetryRepository.save(telemetry);
    }

    @Transactional(readOnly = true)
    public List<Telemetry> getLatestTelemetry() {
        log.debug("Fetching latest 100 telemetry records");
        return telemetryRepository.findTop100ByOrderByCapturedAtDesc();
    }
}
