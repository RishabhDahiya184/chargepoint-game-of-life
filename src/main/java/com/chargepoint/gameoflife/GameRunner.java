package com.chargepoint.gameoflife;

import com.chargepoint.gameoflife.service.SimulationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GameRunner implements CommandLineRunner {

    private final SimulationService simulationService;

    @Override
    public void run(String... args) throws Exception {
        simulationService.run();
    }
}